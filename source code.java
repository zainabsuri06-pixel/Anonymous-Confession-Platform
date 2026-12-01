import java.util.*;

public class ConfessionDSA {
    static Scanner input = new Scanner(System.in);
    static ArrayList<Confession> posts = new ArrayList<>();
    static Stack<Confession> deletedPosts = new Stack<>();
    static Queue<Confession> reports = new LinkedList<>();

    static Confession findPost(int id) {
        for (Confession c : posts) if (c.id == id) return c;
        return null;
    }

    static void addPost() {
        System.out.print("Enter ID: "); int id = input.nextInt(); input.nextLine();
        if (findPost(id) != null) { System.out.println("ID already exists!"); return; }
        System.out.print("Enter University: "); String u = input.nextLine();
        System.out.print("Enter Category: "); String c = input.nextLine();
        System.out.print("Enter Confession: "); String m = input.nextLine();
        if (u.trim().isEmpty() || c.trim().isEmpty() || m.trim().isEmpty()) {
            System.out.println("Fields cannot be empty!"); return;
        }
        posts.add(new Confession(id, m, u, c));
        System.out.println("Confession posted anonymously!");
    }

    static void viewPosts() {
        if (posts.isEmpty()) { System.out.println("No confessions available!"); return; }
        for (Confession c : posts) c.display();
    }

    static void searchPost() {
        System.out.print("Enter ID: "); Confession c = findPost(input.nextInt());
        if (c != null) c.display(); else System.out.println("Confession not found!");
    }

    static void filterUniversity() {
        input.nextLine(); System.out.print("Enter University: "); String u = input.nextLine();
        boolean found = false;
        for (Confession c : posts) if (c.university.equalsIgnoreCase(u)) { c.display(); found = true; }
        if (!found) System.out.println("No posts found!");
    }

    static void addLike() {
        System.out.print("Enter ID: "); Confession c = findPost(input.nextInt());
        if (c != null) { c.addLike(); System.out.println("Like added!"); }
        else System.out.println("Post not found!");
    }

    static void sortPosts() {
        for (int i = 0; i < posts.size() - 1; i++)
            for (int j = 0; j < posts.size() - i - 1; j++)
                if (posts.get(j).likes < posts.get(j + 1).likes) {
                    Confession t = posts.get(j); posts.set(j, posts.get(j + 1)); posts.set(j + 1, t);
                }
        System.out.println("Posts sorted by likes!"); viewPosts();
    }

    static void reportPost() {
        System.out.print("Enter ID: "); Confession c = findPost(input.nextInt());
        if (c != null) { reports.add(c); System.out.println("Post added to report queue!"); }
        else System.out.println("Post not found!");
    }

    static void reviewReport() {
        if (reports.isEmpty()) { System.out.println("No reports available!"); return; }
        System.out.println("Next report:"); reports.poll().display();
    }

    static void deletePost() {
        System.out.print("Enter ID: "); int id = input.nextInt();
        for (int i = 0; i < posts.size(); i++)
            if (posts.get(i).id == id) { deletedPosts.push(posts.remove(i)); System.out.println("Post deleted!"); return; }
        System.out.println("Post not found!");
    }

    static void restorePost() {
        if (deletedPosts.isEmpty()) { System.out.println("No deleted posts!"); return; }
        posts.add(deletedPosts.pop()); System.out.println("Post restored!");
    }

    static void binarySearch() {
        for (int i = 0; i < posts.size() - 1; i++)
            for (int j = 0; j < posts.size() - i - 1; j++)
                if (posts.get(j).id > posts.get(j + 1).id) {
                    Confession t = posts.get(j); posts.set(j, posts.get(j + 1)); posts.set(j + 1, t);
                }
        System.out.print("Enter ID: "); int id = input.nextInt(), low = 0, high = posts.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2, cur = posts.get(mid).id;
            if (cur == id) { System.out.println("Post found!"); posts.get(mid).display(); return; }
            else if (cur < id) low = mid + 1; else high = mid - 1;
        }
        System.out.println("Post not found!");
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== ANONYMOUS CONFESSION =====");
            System.out.println("1.Add 2.View 3.Linear Search 4.Filter 5.Like 6.Sort by Likes");
            System.out.println("7.Report 8.Review Reports 9.Delete 10.Restore 11.Binary Search 0.Exit");
            System.out.print("Enter choice: "); choice = input.nextInt();
            switch (choice) {
                case 1: addPost(); break; case 2: viewPosts(); break;
                case 3: searchPost(); break; case 4: filterUniversity(); break;
                case 5: addLike(); break; case 6: sortPosts(); break;
                case 7: reportPost(); break; case 8: reviewReport(); break;
                case 9: deletePost(); break; case 10: restorePost(); break;
                case 11: binarySearch(); break;
                case 0: System.out.println("Program closed!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
        input.close();
    }
}

class Confession {
    int id, likes;
    String message, university, category;
    Confession(int id, String m, String u, String c) {
        this.id = id; message = m; university = u; category = c;
    }
    void addLike() { likes++; }
    void display() {
        System.out.println("\nID: " + id + " | University: " + university + " | Category: " + category);
        System.out.println("User: Anonymous | Likes: " + likes + "\nMessage: " + message);
        System.out.println("-------------------------");
    }
}
