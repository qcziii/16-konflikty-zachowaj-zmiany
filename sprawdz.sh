#!/usr/bin/env bash
# Checks the exercise you are working on (the number is read from src/test/resources/cwiczenie.properties).
# Run from the repository root, on your own branch, AFTER you have finished the merge (or rebase):
#   ./sprawdz.sh        (on Windows: Git Bash)
# Checks: merge/rebase finished, both branches really merged in, no conflict markers,
# everything committed, and all tests (yours, the examiner's and the old ones) pass.
cd "$(dirname "$0")" || exit 1
source scripts/lib.sh

PROPS=src/test/resources/cwiczenie.properties
if [ ! -f "$PROPS" ]; then
  echo "Nie jesteś na gałęzi ćwiczenia (brak $PROPS)."
  echo "Zacznij od: git switch -c moje-01 origin/cw01-kursant   (szczegóły w README.md)"
  exit 1
fi
NUM=$(grep '^cwiczenie=' "$PROPS" | cut -d= -f2 | tr -d '\r ')
MODE=merge; [ "$NUM" = "10" ] && MODE=rebase
echo "Ćwiczenie $NUM ($MODE), gałąź: $(git rev-parse --abbrev-ref HEAD)"

ref() { # origin/cwNN-x if it exists, else the local branch
  if git rev-parse -q --verify "origin/cw$NUM-$1" > /dev/null; then echo "origin/cw$NUM-$1"; else echo "cw$NUM-$1"; fi
}
EGZ=$(ref egzaminator)
KUR=$(ref kursant)
GITDIR=$(git rev-parse --git-dir)

if [ -f "$GITDIR/MERGE_HEAD" ]; then
  bad "Merge nie jest skończony: rozwiąż konflikty, 'git add' i 'git commit' (albo 'git merge --abort')"
elif [ -d "$GITDIR/rebase-merge" ] || [ -d "$GITDIR/rebase-apply" ]; then
  bad "Rebase nie jest skończony: rozwiąż konflikty, 'git add' i 'git rebase --continue' (albo 'git rebase --abort')"
else
  ok "Nie ma rozpoczętego, a niedokończonego merge'a ani rebase'a"
fi

if git merge-base --is-ancestor "$EGZ" HEAD 2> /dev/null; then
  ok "Zmiany egzaminatora ($EGZ) są w historii Twojej gałęzi"
else
  bad "Zmian egzaminatora ($EGZ) nie ma w historii: zrób 'git merge $EGZ'$( [ $MODE = rebase ] && echo " (tu: git rebase $EGZ)")"
fi

if [ $MODE = merge ]; then
  if git merge-base --is-ancestor "$KUR" HEAD 2> /dev/null; then
    ok "Twoje zmiany ($KUR) są w historii"
  else
    bad "Brakuje Twoich commitów z $KUR: pracuj na gałęzi założonej z $KUR"
  fi
else
  MERGES=$(git rev-list --merges "$EGZ..HEAD" | wc -l | tr -d ' ')
  if [ "$MERGES" = "0" ]; then ok "Historia liniowa (bez commitów merge'a)"; else bad "Są commity merge'a ($MERGES): to ćwiczenie robimy rebase'em"; fi
  MISSING=""
  while IFS= read -r subject; do
    git log --format=%s "$EGZ..HEAD" | grep -qxF "$subject" || MISSING="$MISSING '$subject'"
  done < <(git log --format=%s "$(git merge-base "$EGZ" "$KUR")..$KUR")
  if [ -z "$MISSING" ]; then ok "Twoje commity są przeniesione na gałąź egzaminatora"; else bad "Brakuje Twoich commitów po rebase:$MISSING"; fi
fi

MARKERS=$(git grep -nE '^(<<<<<<<|>>>>>>>|\|\|\|\|\|\|\|)( |$)|^=======$' -- . ':!*.md' 2> /dev/null)
if [ -z "$MARKERS" ]; then ok "Brak znaczników konfliktu w plikach"; else bad "Znaczniki konfliktu w plikach:"; printf '%s\n' "$MARKERS" | head -8 | sed 's/^/           /'; fi

if [ -z "$(git status --porcelain --untracked-files=no)" ]; then
  ok "Wszystko zacommitowane"
else
  bad "Masz niezacommitowane zmiany (git status): wynik rozwiązania konfliktu musi trafić do commita"
fi

run_tests .
summary
