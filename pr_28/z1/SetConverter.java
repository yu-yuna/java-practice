package pr_28.z1;

import java.util.HashSet;
import java.util.TreeSet;

public class SetConverter {

    public TreeSet<String> convert(HashSet<String> set) {
        return new TreeSet<>(set);
    }
}