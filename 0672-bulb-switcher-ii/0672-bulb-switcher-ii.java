class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);

        Set<Integer> set = new HashSet<>();

        int state = (1 << n) - 1;

        helper(n, 1, presses, 0, state, set);

        return set.size();
    }

    private void helper(int n, int button, int presses,
                        int used, int state, Set<Integer> set) {

        if (used > presses) {
            return;
        }

        if (button == 5) {
            if ((presses - used) % 2 == 0) {
                set.add(state);
            }
            return;
        }

       
        helper(n, button + 1, presses, used, state, set);

       
        int newState = flip(n, state, button);

        helper(n, button + 1, presses, used + 1, newState, set);
    }

    private int flip(int n, int state, int button) {
        for (int i = 1; i <= n; i++) {
            if (button == 1 ||
                (button == 2 && i % 2 == 0) ||
                (button == 3 && i % 2 == 1) ||
                (button == 4 && i % 3 == 1)) {

                state ^= (1 << (i - 1));
            }
        }

        return state;
    }
}