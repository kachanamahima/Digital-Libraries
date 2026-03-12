import java.util.*;

/*
 * ╔══════════════════════════════════════════════════════════════════════════╗
 * ║          GRANTH – Digital Library  |  Console-Based DS Version          ║
 * ║                  Mapped to Course Outcomes (CO1–CO6)                    ║
 * ╠══════════════════════════════════════════════════════════════════════════╣
 * ║  CO1 – Algorithm Analysis, Searching & Sorting                          ║
 * ║  CO2 – ADTs: Singly Linked List, Doubly Linked List, Circular LL        ║
 * ║  CO3 – Stacks, Queues (array-based & linked), Circular Queue, Heap/PQ  ║
 * ║  CO4 – Hash Tables (chaining), Java Collections (Map, List, Deque)      ║
 * ║  CO5 – Practical Applications of Linear Data Structures                 ║
 * ║  CO6 – Full Program & Application Development using DS                  ║
 * ╚══════════════════════════════════════════════════════════════════════════╝
 */

public class GranthLibrary {

    // ════════════════════════════════════════════════════════════
    //  BOOK  –  Basic data model used across all DS structures
    // ════════════════════════════════════════════════════════════

    static class Book {
        int     id, readPrice, audioPrice, pages;
        String  genre, title, author, summary;
        boolean hasAudio;

        Book(int id, String genre, String title, String author,
             int readPrice, int audioPrice, boolean hasAudio,
             String summary, int pages) {
            this.id = id; this.genre = genre; this.title = title;
            this.author = author; this.readPrice = readPrice;
            this.audioPrice = audioPrice; this.hasAudio = hasAudio;
            this.summary = summary; this.pages = pages;
        }

        // Short one-line display used in listings
        String brief() {
            return String.format("[%3d] %-42s by %-22s  Rs.%3d%s",
                id, trunc(title,42), trunc(author,22), readPrice,
                hasAudio ? " | Audio Rs."+audioPrice : "");
        }

        static String trunc(String s, int max) {
            return s.length() <= max ? s : s.substring(0, max-2)+"..";
        }
    }

    // ════════════════════════════════════════════════════════════
    //  CO2 – Singly Linked List  (main BOOK CATALOG)
    //        Operations: insert, search, delete, traverse, cycle-detect
    // ════════════════════════════════════════════════════════════

    static class SLLNode {          // CO2: SLL node
        Book    data;
        SLLNode next;
        SLLNode(Book b) { data = b; }
    }

    static class BookCatalog {
        SLLNode head;
        int     size;

        // CO2: Insert at tail – O(n)
        void insert(Book b) {
            SLLNode node = new SLLNode(b);
            if (head == null) { head = node; }
            else { SLLNode c = head; while (c.next != null) c = c.next; c.next = node; }
            size++;
        }

        // CO2: Delete by id – O(n)
        boolean delete(int id) {
            if (head == null) return false;
            if (head.data.id == id) { head = head.next; size--; return true; }
            SLLNode c = head;
            while (c.next != null) {
                if (c.next.data.id == id) { c.next = c.next.next; size--; return true; }
                c = c.next;
            }
            return false;
        }

        // CO1 + CO2: Linear search by id – O(n)
        Book findById(int id) {
            SLLNode c = head;
            while (c != null) { if (c.data.id == id) return c.data; c = c.next; }
            return null;
        }

        // CO1 + CO2: Linear search by genre – O(n)
        List<Book> byGenre(String genre) {
            List<Book> out = new ArrayList<>();
            SLLNode c = head;
            while (c != null) { if (c.data.genre.equals(genre)) out.add(c.data); c = c.next; }
            return out;
        }

        // CO1 + CO2: Linear search by keyword – O(n)
        List<Book> byKeyword(String kw) {
            List<Book> out = new ArrayList<>();
            SLLNode c = head;
            String lo = kw.toLowerCase();
            while (c != null) {
                if (c.data.title.toLowerCase().contains(lo) ||
                    c.data.author.toLowerCase().contains(lo)) out.add(c.data);
                c = c.next;
            }
            return out;
        }

        // CO2: Full traversal – O(n)
        List<Book> all() {
            List<Book> out = new ArrayList<>();
            SLLNode c = head;
            while (c != null) { out.add(c.data); c = c.next; }
            return out;
        }

        int count() { return size; }

        // CO2: Cycle detection via Floyd's algorithm – O(n) time, O(1) space
        boolean hasCycle() {
            SLLNode slow = head, fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next; fast = fast.next.next;
                if (slow == fast) return true;
            }
            return false;
        }
    }

    // ════════════════════════════════════════════════════════════
    //  CO2 – Doubly Linked List  (READING HISTORY)
    //        Operations: insert, forward-traverse, reverse-traverse
    // ════════════════════════════════════════════════════════════

    static class DLLNode {          // CO2: DLL node with prev & next pointers
        String  entry;
        DLLNode prev, next;
        DLLNode(String e) { entry = e; }
    }

    static class ReadingHistory {
        DLLNode head, tail;
        int     size;

        // CO2: Insert at front (most recent first) – O(1)
        void add(String entry) {
            DLLNode node = new DLLNode(entry);
            if (head == null) { head = tail = node; }
            else { node.next = head; head.prev = node; head = node; }
            size++;
        }

        // CO2: Forward traversal (newest → oldest) – O(n)
        void printForward() {
            if (head == null) { System.out.println("  (no history yet)"); return; }
            DLLNode c = head; int i = 1;
            while (c != null) { System.out.println("  " + i++ + ". " + c.entry); c = c.next; }
        }

        // CO2: Reverse traversal (oldest → newest) – O(n)
        void printReverse() {
            if (tail == null) { System.out.println("  (no history yet)"); return; }
            DLLNode c = tail; int i = 1;
            while (c != null) {
                System.out.println("  " + i++ + ". " + c.entry + "  [oldest→newest]");
                c = c.prev;
            }
        }
    }

    // ════════════════════════════════════════════════════════════
    //  CO2 – Circular Linked List  (FEATURED BOOKS CAROUSEL)
    //        Rotates endlessly — models a homepage book carousel
    // ════════════════════════════════════════════════════════════

    static class CLLNode {          // CO2: CLL node; tail.next = head
        Book    data;
        CLLNode next;
        CLLNode(Book b) { data = b; }
    }

    static class FeaturedCarousel {
        CLLNode tail;   // tail.next == head (circular)
        int     size;

        // CO2: Insert into circular LL – O(1) with tail pointer
        void insert(Book b) {
            CLLNode node = new CLLNode(b);
            if (tail == null) { tail = node; tail.next = tail; }
            else { node.next = tail.next; tail.next = node; tail = node; }
            size++;
        }

        // CO2: Traverse circular LL (show n items) – O(n)
        void showFeatured(int n) {
            if (tail == null) return;
            CLLNode c = tail.next;  // start from head
            System.out.println("\n  ╔══ ✦ FEATURED PICKS ══╗");
            for (int i = 0; i < Math.min(n, size); i++) {
                System.out.printf("  ║ %d. %-38s ║%n", i+1, Book.trunc(c.data.title,38));
                c = c.next;
            }
            System.out.println("  ╚═══════════════════════╝");
        }
    }

    // ════════════════════════════════════════════════════════════
    //  CO3 – Array-based STACK  (PAGE NAVIGATION / BACK BUTTON)
    // ════════════════════════════════════════════════════════════

    static class NavStack {
        private String[] arr = new String[100]; // CO3: fixed-size array stack
        private int      top = -1;

        void push(String page) { if (top < arr.length-1) arr[++top] = page; }  // O(1)
        String pop()  { return top >= 0 ? arr[top--] : "HOME"; }               // O(1)
        String peek() { return top >= 0 ? arr[top]   : "HOME"; }               // O(1)
        boolean isEmpty() { return top < 0; }
        int     size()    { return top + 1; }
    }

    // ════════════════════════════════════════════════════════════
    //  CO3 – Linked-list QUEUE  (CHECKOUT ORDER PROCESSING)
    // ════════════════════════════════════════════════════════════

    static class CheckoutQueue {
        private static class QNode { String item; QNode next; QNode(String s){item=s;} }
        private QNode front, rear;
        private int   size;

        void enqueue(String item) {                   // CO3: enqueue O(1)
            QNode node = new QNode(item);
            if (rear == null) { front = rear = node; }
            else { rear.next = node; rear = node; }
            size++;
        }
        String dequeue() {                            // CO3: dequeue O(1)
            if (front == null) return null;
            String val = front.item; front = front.next;
            if (front == null) rear = null;
            size--; return val;
        }
        boolean isEmpty() { return front == null; }
        int     size()    { return size; }
    }

    // ════════════════════════════════════════════════════════════
    //  CO3 – Circular QUEUE  (RECENTLY VIEWED — fixed window of 5)
    // ════════════════════════════════════════════════════════════

    static class RecentQueue {
        private String[] arr;                         // CO3: circular queue array
        private int front, rear, count, cap;

        RecentQueue(int cap) {
            this.cap = cap; arr = new String[cap]; front = 0; rear = -1;
        }

        void enqueue(String item) {                   // CO3: circular wrap O(1)
            rear = (rear + 1) % cap;
            if (count < cap) count++; else front = (front + 1) % cap;
            arr[rear] = item;
        }

        void print() {                                // CO3: circular traversal O(n)
            if (count == 0) { System.out.println("  (none yet)"); return; }
            System.out.println("  Most recent first:");
            for (int i = 0; i < count; i++) {
                int idx = ((rear - i) + cap) % cap;
                System.out.println("  " + (i+1) + ". " + arr[idx]);
            }
        }
    }

    // ════════════════════════════════════════════════════════════
    //  CO3 – Min-Heap / Priority Queue  (CHEAPEST BOOKS FIRST)
    //        Prioritised processing — CO3 requirement
    // ════════════════════════════════════════════════════════════

    static class BookMinHeap {
        private Book[] heap;                          // CO3: heap array
        private int    size;

        BookMinHeap(int cap) { heap = new Book[cap]; }

        void insert(Book b) {                         // CO3: insert + heapify-up O(log n)
            if (size >= heap.length) return;
            heap[size] = b;
            int i = size++;
            while (i > 0) {
                int p = (i-1)/2;
                if (heap[p].readPrice > heap[i].readPrice) {
                    Book t = heap[p]; heap[p] = heap[i]; heap[i] = t; i = p;
                } else break;
            }
        }

        Book extractMin() {                           // CO3: extract-min + heapify-down O(log n)
            if (size == 0) return null;
            Book min = heap[0]; heap[0] = heap[--size];
            int i = 0;
            while (true) {
                int l=2*i+1, r=2*i+2, s=i;
                if (l<size && heap[l].readPrice < heap[s].readPrice) s=l;
                if (r<size && heap[r].readPrice < heap[s].readPrice) s=r;
                if (s==i) break;
                Book t=heap[i]; heap[i]=heap[s]; heap[s]=t; i=s;
            }
            return min;
        }

        boolean isEmpty() { return size == 0; }

        List<Book> drainSorted() {
            List<Book> out = new ArrayList<>();
            while (!isEmpty()) out.add(extractMin());
            return out;
        }
    }

    // ════════════════════════════════════════════════════════════
    //  CO4 – Hash Table with CHAINING  (USER AUTHENTICATION)
    //        Custom implementation (not Java's HashMap)
    // ════════════════════════════════════════════════════════════

    static class UserHashTable {
        private static class UNode {                  // CO4: chaining node
            String email, name, password; UNode next;
            UNode(String e,String n,String p){email=e;name=n;password=p;}
        }
        private UNode[] buckets;
        private int     capacity;

        UserHashTable(int cap) { capacity = cap; buckets = new UNode[cap]; }

        // CO4: Hash function (polynomial rolling hash) – O(k)
        private int hash(String key) {
            int h = 0;
            for (char c : key.toCharArray()) h = (h * 31 + c) % capacity;
            return Math.abs(h);
        }

        // CO4: Insert with chaining – O(1) average
        boolean register(String email, String name, String pass) {
            int idx = hash(email);
            UNode c = buckets[idx];
            while (c != null) { if (c.email.equals(email)) return false; c = c.next; }
            UNode node = new UNode(email, name, pass);
            node.next = buckets[idx]; buckets[idx] = node;
            return true;
        }

        // CO4: Search with chaining – O(1) average
        String[] login(String email, String pass) {
            int idx = hash(email);
            UNode c = buckets[idx];
            while (c != null) {
                if (c.email.equals(email) && c.password.equals(pass))
                    return new String[]{c.name, c.email};
                c = c.next;
            }
            return null;
        }
    }

    // ════════════════════════════════════════════════════════════
    //  CO4 – Java Collections  (cart, progress, purchased, genres)
    //        LinkedList (cart), HashMap (progress, purchased, genres)
    // ════════════════════════════════════════════════════════════

    // CO4 + CO5: Cart as Java LinkedList – practical linear DS
    static LinkedList<int[]> cart = new LinkedList<>();
    // {bookId, type(0=read/1=audio), price}

    // CO4: Progress stored in HashMap – O(1) get/put
    static HashMap<Integer, Integer> progressMap = new HashMap<>();

    // CO4: Purchase records in HashMap – O(1) lookup
    static HashMap<String, Boolean>  purchased   = new HashMap<>();

    // CO4: Genre name & icon index – O(1) lookup
    static HashMap<String, String>   genreNames  = new HashMap<>();
    static HashMap<String, String>   genreIcons  = new HashMap<>();

    // ════════════════════════════════════════════════════════════
    //  CO1 – SORTING ALGORITHMS (applied on book result lists)
    //        Bubble, Selection, Insertion, Merge, Quick
    // ════════════════════════════════════════════════════════════

    // CO1: Bubble Sort by title – O(n²) time, O(1) space
    static void bubbleSort(List<Book> b) {
        int n = b.size();
        for (int i = 0; i < n-1; i++)
            for (int j = 0; j < n-i-1; j++)
                if (b.get(j).title.compareToIgnoreCase(b.get(j+1).title) > 0) {
                    Book t=b.get(j); b.set(j,b.get(j+1)); b.set(j+1,t);
                }
    }

    // CO1: Selection Sort by read-price ascending – O(n²)
    static void selectionSort(List<Book> b) {
        int n = b.size();
        for (int i = 0; i < n-1; i++) {
            int min = i;
            for (int j = i+1; j < n; j++)
                if (b.get(j).readPrice < b.get(min).readPrice) min = j;
            Book t=b.get(i); b.set(i,b.get(min)); b.set(min,t);
        }
    }

    // CO1: Insertion Sort by author – O(n²) worst, O(n) best
    static void insertionSort(List<Book> b) {
        for (int i = 1; i < b.size(); i++) {
            Book key = b.get(i); int j = i-1;
            while (j >= 0 && b.get(j).author.compareToIgnoreCase(key.author) > 0) {
                b.set(j+1, b.get(j)); j--;
            }
            b.set(j+1, key);
        }
    }

    // CO1: Merge Sort by pages – O(n log n) time, O(n) space
    static void mergeSort(List<Book> b, int l, int r) {
        if (l >= r) return;
        int m = (l+r)/2;
        mergeSort(b, l, m); mergeSort(b, m+1, r);
        List<Book> L=new ArrayList<>(b.subList(l,m+1)), R=new ArrayList<>(b.subList(m+1,r+1));
        int i=0, j=0, k=l;
        while (i<L.size() && j<R.size())
            b.set(k++, L.get(i).pages <= R.get(j).pages ? L.get(i++) : R.get(j++));
        while (i<L.size()) b.set(k++,L.get(i++));
        while (j<R.size()) b.set(k++,R.get(j++));
    }

    // CO1: Quick Sort by price descending – O(n log n) avg, O(n²) worst
    static void quickSort(List<Book> b, int lo, int hi) {
        if (lo >= hi) return;
        int p = partition(b, lo, hi);
        quickSort(b, lo, p-1); quickSort(b, p+1, hi);
    }
    static int partition(List<Book> b, int lo, int hi) {
        int pivot = b.get(hi).readPrice; int i = lo-1;
        for (int j=lo; j<hi; j++)
            if (b.get(j).readPrice >= pivot) {
                i++; Book t=b.get(i); b.set(i,b.get(j)); b.set(j,t);
            }
        i++; Book t=b.get(i); b.set(i,b.get(hi)); b.set(hi,t);
        return i;
    }

    // CO1: Binary Search on title-sorted list – O(log n)
    static int binarySearch(List<Book> b, String title) {
        int lo=0, hi=b.size()-1;
        while (lo<=hi) {
            int mid=(lo+hi)/2, cmp=b.get(mid).title.compareToIgnoreCase(title);
            if (cmp==0) return mid; else if (cmp<0) lo=mid+1; else hi=mid-1;
        }
        return -1;
    }

    // ════════════════════════════════════════════════════════════
    //  GLOBAL STATE
    // ════════════════════════════════════════════════════════════

    static BookCatalog      catalog  = new BookCatalog();
    static UserHashTable    users    = new UserHashTable(64);  // CO4
    static NavStack         navStack = new NavStack();          // CO3
    static CheckoutQueue    checkoutQ= new CheckoutQueue();     // CO3
    static RecentQueue      recentQ  = new RecentQueue(5);      // CO3
    static ReadingHistory   history  = new ReadingHistory();    // CO2
    static FeaturedCarousel carousel = new FeaturedCarousel();  // CO2
    static Scanner          sc       = new Scanner(System.in);
    static String           currentUser  = null;
    static String           currentEmail = null;

    // ════════════════════════════════════════════════════════════
    //  LOAD DATA – CO2: build SLL; CO4: init HashMaps
    // ════════════════════════════════════════════════════════════

    static void loadData() {
        // CO4: Populate genre HashMaps
        String[][] g = {
            {"mystery","Mystery & Thriller","🔍"},{"scifi","Sci-Fi & Fantasy","🚀"},
            {"history","History & Culture","🏛️"},{"philosophy","Philosophy","🧠"},
            {"biography","Biography","👤"},{"selfhelp","Self-Help","⭐"},
            {"classic","World Classics","📜"}
        };
        for (String[] x : g) { genreNames.put(x[0],x[1]); genreIcons.put(x[0],x[2]); }

        // CO2: Insert all 105 books into Singly Linked List

        // ── MYSTERY & THRILLER (15 books) ──
        catalog.insert(new Book(1,"mystery","The Silent Patient","Alex Michaelides",79,129,true,"Alicia Berenson shoots her husband five times then never speaks again. A gripping psychological thriller.",336));
        catalog.insert(new Book(2,"mystery","The Girl with the Dragon Tattoo","Stieg Larsson",89,149,true,"A journalist and hacker investigate a decades-old disappearance in a powerful Swedish family.",465));
        catalog.insert(new Book(3,"mystery","Gone Girl","Gillian Flynn",79,129,true,"On their anniversary Amy Dunne disappears. Her husband Nick becomes the prime suspect.",422));
        catalog.insert(new Book(4,"mystery","And Then There Were None","Agatha Christie",59,99,true,"Ten strangers lured to an island, murdered one by one. The greatest mystery novel ever written.",264));
        catalog.insert(new Book(5,"mystery","The Da Vinci Code","Dan Brown",79,139,true,"A murder in the Louvre exposes a secret that could shake the foundations of Christianity.",454));
        catalog.insert(new Book(6,"mystery","Big Little Lies","Liane Moriarty",69,119,true,"Three women, a school fundraising night, and one terrible secret spiral into murder.",460));
        catalog.insert(new Book(7,"mystery","In the Woods","Tana French",69,119,false,"A detective investigates murder near the woods where he survived a childhood tragedy he cannot remember.",429));
        catalog.insert(new Book(8,"mystery","The Hound of the Baskervilles","Arthur Conan Doyle",49,89,true,"Sherlock Holmes investigates a supernatural hound stalking the Baskerville family on Devon moors.",256));
        catalog.insert(new Book(9,"mystery","Verity","Colleen Hoover",79,129,true,"A struggling author discovers confessions darker than any thriller in a famous author's manuscript.",336));
        catalog.insert(new Book(10,"mystery","Sharp Objects","Gillian Flynn",69,109,false,"Reporter Camille Preaker unearths dark family secrets while covering a murder in her hometown.",254));
        catalog.insert(new Book(11,"mystery","The Woman in the Window","A.J. Finn",79,129,true,"An agoraphobic woman believes she witnessed a crime through her window. A tense twisty thriller.",427));
        catalog.insert(new Book(12,"mystery","Rebecca","Daphne du Maurier",59,99,true,"A young woman comes to Manderley, a gothic estate haunted by the memory of the first wife Rebecca.",376));
        catalog.insert(new Book(13,"mystery","Before I Go to Sleep","S.J. Watson",69,109,false,"A woman wakes every day without memory, piecing together her past and a terrifying present truth.",359));
        catalog.insert(new Book(14,"mystery","The No. 1 Ladies Detective Agency","Alexander McCall Smith",59,89,true,"Botswana's only female detective solves cases with wit and deep insight into human nature.",226));
        catalog.insert(new Book(15,"mystery","I Am Pilgrim","Terry Hayes",89,149,true,"A retired intelligence agent races to stop a plot to unleash a bio-engineered plague.",703));

        // ── SCI-FI & FANTASY (15 books) ──
        catalog.insert(new Book(16,"scifi","Dune","Frank Herbert",99,159,true,"On Arrakis Paul Atreides navigates politics, religion, and prophecy in a battle for precious spice.",688));
        catalog.insert(new Book(17,"scifi","The Hitchhiker's Guide to the Galaxy","Douglas Adams",69,119,true,"Earth is demolished for a hyperspace bypass. Arthur Dent is whisked into the universe. Pure genius.",224));
        catalog.insert(new Book(18,"scifi","Ender's Game","Orson Scott Card",79,129,true,"Child prodigy Ender Wiggin is trained to lead Earth's forces against alien invasion.",324));
        catalog.insert(new Book(19,"scifi","The Martian","Andy Weir",79,129,true,"An astronaut stranded alone on Mars must science his way to survival until rescue arrives.",369));
        catalog.insert(new Book(20,"scifi","Project Hail Mary","Andy Weir",89,149,true,"A lone astronaut wakes millions of miles from Earth and may be humanity's last hope.",476));
        catalog.insert(new Book(21,"scifi","1984","George Orwell",59,99,true,"In a totalitarian future Winston Smith secretly rebels against the omniscient Big Brother.",328));
        catalog.insert(new Book(22,"scifi","Brave New World","Aldous Huxley",59,99,true,"Humans are genetically engineered for happiness at the cost of freedom, creativity, and truth.",311));
        catalog.insert(new Book(23,"scifi","The Name of the Wind","Patrick Rothfuss",89,149,true,"Legendary Kvothe tells the story of his remarkable life — magic school, music, mythic danger.",662));
        catalog.insert(new Book(24,"scifi","Foundation","Isaac Asimov",69,109,true,"Hari Seldon predicts the fall of civilization and creates a plan spanning thousands of years.",244));
        catalog.insert(new Book(25,"scifi","The Left Hand of Darkness","Ursula K. Le Guin",69,109,false,"A human envoy visits a planet where inhabitants have no fixed gender, exploring identity and politics.",286));
        catalog.insert(new Book(26,"scifi","Flowers for Algernon","Daniel Keyes",59,99,true,"Charlie Gordon undergoes an experimental procedure that raises his IQ with heartbreaking consequences.",311));
        catalog.insert(new Book(27,"scifi","The Giver","Lois Lowry",49,89,true,"Jonas is chosen Receiver of Memory and discovers the dark truth behind his community's sameness.",179));
        catalog.insert(new Book(28,"scifi","Recursion","Blake Crouch",79,129,true,"Memory-restoration technology that rewrites entire timelines. A mind-bending thriller about reality.",342));
        catalog.insert(new Book(29,"scifi","The Blade Itself","Joe Abercrombie",79,129,false,"A barbarian, a torturer, and an inquisitor are brought together by a wizard with dark plans.",531));
        catalog.insert(new Book(30,"scifi","Mistborn","Brandon Sanderson",89,149,true,"A street thief joins rebels plotting to overthrow a tyrannical god-emperor under skies of ash.",647));

        // ── HISTORY & CULTURE (15 books) ──
        catalog.insert(new Book(31,"history","Sapiens","Yuval Noah Harari",99,159,true,"A brief history of humankind from the Stone Age to the Silicon Age. Compelling and controversial.",443));
        catalog.insert(new Book(32,"history","The Silk Roads","Peter Frankopan",99,169,true,"A radical new history placing Asia and the Middle East at the centre of human civilization.",636));
        catalog.insert(new Book(33,"history","Guns, Germs and Steel","Jared Diamond",89,149,true,"Why did some civilisations conquer others? Geography and environment shaped humanity's fate.",498));
        catalog.insert(new Book(34,"history","The Diary of a Young Girl","Anne Frank",59,99,true,"Anne Frank's diary written while hiding from the Nazis. A testament to the human spirit.",283));
        catalog.insert(new Book(35,"history","A Short History of Nearly Everything","Bill Bryson",89,149,true,"Bryson explains how we came to understand our world with warmth, wit, and wonder.",544));
        catalog.insert(new Book(36,"history","The Wright Brothers","David McCullough",79,129,true,"The story of Orville and Wilbur Wright who changed the world with their passion for flight.",320));
        catalog.insert(new Book(37,"history","Indian Summer","Alex von Tunzelmann",89,149,false,"The final days of the British Raj — Nehru, Jinnah, Gandhi, and Mountbatten in partition.",404));
        catalog.insert(new Book(38,"history","The Emperor of All Maladies","Siddhartha Mukherjee",99,169,true,"A biography of cancer spanning 4600 years of history and modern breakthroughs in medicine.",571));
        catalog.insert(new Book(39,"history","Salt: A World History","Mark Kurlansky",79,129,false,"How a simple mineral shaped civilisations, sparked wars, and revolutionised economies.",484));
        catalog.insert(new Book(40,"history","The Making of the Atomic Bomb","Richard Rhodes",99,169,true,"The definitive account of how the bomb was built — the science, people, and moral questions.",886));
        catalog.insert(new Book(41,"history","SPQR","Mary Beard",89,149,true,"A groundbreaking history of ancient Rome asking how a small town became a world empire.",606));
        catalog.insert(new Book(42,"history","The Anarchy","William Dalrymple",99,169,true,"How the East India Company seized an entire subcontinent — a troubling corporate takeover.",534));
        catalog.insert(new Book(43,"history","The Story of Art","E.H. Gombrich",99,159,false,"The world's most famous introduction to painting and sculpture spanning 32,000 years.",688));
        catalog.insert(new Book(44,"history","Churchill: A Life","Martin Gilbert",99,169,false,"The definitive biography of Winston Churchill — one of the twentieth century's most complex figures.",1066));
        catalog.insert(new Book(45,"history","The Travels of Ibn Battuta","Ibn Battuta",69,109,true,"A 14th-century scholar travels 75,000 miles across the known world. History's greatest travel record.",392));

        // ── PHILOSOPHY (15 books) ──
        catalog.insert(new Book(46,"philosophy","Meditations","Marcus Aurelius",49,89,true,"Personal writings of the Roman Emperor — profound guide to self-improvement and clarity.",254));
        catalog.insert(new Book(47,"philosophy","Man's Search for Meaning","Viktor Frankl",49,89,true,"Holocaust survivor Frankl reveals how finding meaning enables survival and founded logotherapy.",165));
        catalog.insert(new Book(48,"philosophy","Thus Spoke Zarathustra","Friedrich Nietzsche",59,99,true,"Introducing the Ubermensch and the death of God. A poetic, provocative philosophical masterpiece.",352));
        catalog.insert(new Book(49,"philosophy","The Republic","Plato",49,89,true,"Socrates debates justice, beauty, and the ideal state. The foundation of Western political philosophy.",417));
        catalog.insert(new Book(50,"philosophy","Being and Time","Martin Heidegger",79,129,false,"Examining the nature of existence, time, and what it means to be a human being.",589));
        catalog.insert(new Book(51,"philosophy","The Art of War","Sun Tzu",39,69,true,"An ancient Chinese treatise on strategy influencing business, politics, and leadership.",98));
        catalog.insert(new Book(52,"philosophy","Critique of Pure Reason","Immanuel Kant",69,109,false,"Human experience is shaped by our minds. A cornerstone of modern philosophy.",785));
        catalog.insert(new Book(53,"philosophy","The Myth of Sisyphus","Albert Camus",49,89,true,"Camus explores the absurdity of human existence and why we must imagine Sisyphus happy.",212));
        catalog.insert(new Book(54,"philosophy","Ethics","Baruch Spinoza",59,89,false,"Written in geometric style — a complete system from God and Nature to human freedom.",381));
        catalog.insert(new Book(55,"philosophy","Tao Te Ching","Laozi",39,69,true,"The founding text of Taoism — 81 chapters on the nature of reality and living in harmony.",111));
        catalog.insert(new Book(56,"philosophy","Zen and the Art of Motorcycle Maintenance","Robert Pirsig",59,99,true,"The metaphysics of quality explored through a cross-country motorcycle journey.",418));
        catalog.insert(new Book(57,"philosophy","The Stranger","Albert Camus",49,89,true,"Meursault kills a man on an Algerian beach in a classic of existentialist literature.",123));
        catalog.insert(new Book(58,"philosophy","Crime and Punishment","Fyodor Dostoevsky",69,109,true,"A student murders a pawnbroker believing himself above morality. A masterpiece of guilt and redemption.",671));
        catalog.insert(new Book(59,"philosophy","The Prince","Niccolo Machiavelli",39,69,true,"The original handbook for political power — blunt, realistic, and endlessly provocative.",140));
        catalog.insert(new Book(60,"philosophy","I and Thou","Martin Buber",49,79,false,"Buber's spiritual philosophy of human existence through dialogue — I-It versus I-Thou relationships.",185));

        // ── BIOGRAPHY (15 books) ──
        catalog.insert(new Book(61,"biography","The Autobiography of Malcolm X","Malcolm X & Alex Haley",79,139,true,"The transformation of a street criminal into a spiritual and political leader.",460));
        catalog.insert(new Book(62,"biography","Long Walk to Freedom","Nelson Mandela",89,149,true,"Mandela's journey from rural boy to prisoner to president — a testament to the human spirit.",630));
        catalog.insert(new Book(63,"biography","Steve Jobs","Walter Isaacson",99,169,true,"The exclusive no-holds-barred biography of Apple's mercurial co-founder — genius and passion.",571));
        catalog.insert(new Book(64,"biography","The Diary of a Young Girl","Anne Frank",59,99,true,"Anne Frank's unforgettable diary written while hiding from the Nazis in Amsterdam.",283));
        catalog.insert(new Book(65,"biography","Wings of Fire","A.P.J. Abdul Kalam",69,119,true,"India's beloved Missile Man and President — from humble beginnings to leading space programs.",204));
        catalog.insert(new Book(66,"biography","I Know Why the Caged Bird Sings","Maya Angelou",69,119,true,"Angelou's memoir of childhood trauma, resilience, and the transformative power of literature.",289));
        catalog.insert(new Book(67,"biography","The Story of My Experiments with Truth","Mahatma Gandhi",69,119,true,"Gandhi's spiritual and political journey — experiments in truth, nonviolence, and simple living.",450));
        catalog.insert(new Book(68,"biography","Elon Musk","Walter Isaacson",119,189,true,"Isaacson's definitive biography of the world's most audacious entrepreneur.",688));
        catalog.insert(new Book(69,"biography","Becoming","Michelle Obama",99,159,true,"Michelle Obama's memoir from Chicago childhood to the White House and finding purpose.",426));
        catalog.insert(new Book(70,"biography","The Diary of a CEO","Steven Bartlett",89,149,true,"33 Laws of Business and Life drawn from Bartlett's journey building a company before age 30.",384));
        catalog.insert(new Book(71,"biography","Shoe Dog","Phil Knight",89,149,true,"Phil Knight's memoir about building Nike from a crazy idea into one of the world's iconic brands.",386));
        catalog.insert(new Book(72,"biography","The Glass Castle","Jeannette Walls",79,129,true,"A remarkable memoir of an unconventional chaotic childhood with nomadic dreamer parents.",288));
        catalog.insert(new Book(73,"biography","Surely You're Joking, Mr. Feynman!","Richard Feynman",79,129,true,"The irreverent hilarious memoir of Nobel Prize-winning physicist Richard Feynman.",391));
        catalog.insert(new Book(74,"biography","Open","Andre Agassi",89,149,true,"One of the most extraordinary sports memoirs — Agassi reveals his deepest secrets.",386));
        catalog.insert(new Book(75,"biography","Leonardo da Vinci","Walter Isaacson",99,169,true,"Based on thousands of notebook pages — a portrait of history's most restlessly curious genius.",624));

        // ── SELF-HELP (15 books) ──
        catalog.insert(new Book(76,"selfhelp","Atomic Habits","James Clear",89,149,true,"The definitive guide to building good habits. Tiny changes that yield remarkable results.",320));
        catalog.insert(new Book(77,"selfhelp","Think and Grow Rich","Napoleon Hill",59,99,true,"After studying 500 successful individuals Hill distilled 13 principles of success.",238));
        catalog.insert(new Book(78,"selfhelp","The 7 Habits of Highly Effective People","Stephen R. Covey",89,149,true,"Covey's timeless framework for personal and professional effectiveness.",432));
        catalog.insert(new Book(79,"selfhelp","Deep Work","Cal Newport",79,129,true,"The ability to focus without distraction is becoming rare and valuable. Rules to develop this superpower.",296));
        catalog.insert(new Book(80,"selfhelp","The Power of Now","Eckhart Tolle",79,129,true,"A guide to spiritual enlightenment through the transformative power of living in the present moment.",229));
        catalog.insert(new Book(81,"selfhelp","Rich Dad Poor Dad","Robert T. Kiyosaki",69,119,true,"What the rich teach their kids about money that the poor and middle class do not.",207));
        catalog.insert(new Book(82,"selfhelp","The Subtle Art of Not Giving a F*ck","Mark Manson",79,129,true,"A counterintuitive approach to life — prioritising what matters and taking responsibility.",224));
        catalog.insert(new Book(83,"selfhelp","How to Win Friends and Influence People","Dale Carnegie",59,99,true,"The classic guide to communication, leadership, and building lasting relationships.",288));
        catalog.insert(new Book(84,"selfhelp","Mindset","Carol S. Dweck",79,129,true,"The growth mindset dramatically changes how we learn and achieve in all areas of life.",277));
        catalog.insert(new Book(85,"selfhelp","The Alchemist","Paulo Coelho",59,99,true,"A young shepherd travels from Spain to Egypt discovering the universe helps those who follow their heart.",208));
        catalog.insert(new Book(86,"selfhelp","Ikigai","Hector Garcia & Francesc Miralles",69,109,true,"The Japanese concept of reason for being explored through the world's longest-lived people.",208));
        catalog.insert(new Book(87,"selfhelp","Can't Hurt Me","David Goggins",89,149,true,"From abusive childhood to Navy SEAL — mastering the mind and pushing beyond all limits.",364));
        catalog.insert(new Book(88,"selfhelp","Thinking, Fast and Slow","Daniel Kahneman",89,149,true,"Kahneman explains two systems driving the way we think and how to make better decisions.",499));
        catalog.insert(new Book(89,"selfhelp","The Compound Effect","Darren Hardy",69,109,true,"Reaping huge rewards from small seemingly insignificant actions — mastering decisive choices.",208));
        catalog.insert(new Book(90,"selfhelp","Essentialism","Greg McKeown",79,129,true,"The disciplined pursuit of less. Discern what is essential and eliminate everything else.",260));

        // ── WORLD CLASSICS (15 books) ──
        catalog.insert(new Book(91,"classic","Pride and Prejudice","Jane Austen",49,89,true,"Elizabeth Bennet and Mr. Darcy's tumultuous courtship — the most beloved love story in English.",432));
        catalog.insert(new Book(92,"classic","War and Peace","Leo Tolstoy",79,139,true,"Five families during the Napoleonic wars — a vast magnificent tapestry of Russian society.",1225));
        catalog.insert(new Book(93,"classic","To Kill a Mockingbird","Harper Lee",59,99,true,"Scout Finch watches her father defend a Black man falsely accused. A masterpiece of justice and courage.",281));
        catalog.insert(new Book(94,"classic","One Hundred Years of Solitude","Gabriel Garcia Marquez",69,119,true,"The magical realist saga of the Buendia family in mythical Macondo — a monumental world literature.",417));
        catalog.insert(new Book(95,"classic","The Great Gatsby","F. Scott Fitzgerald",49,89,true,"Jay Gatsby pursues Daisy Buchanan through parties and illusions of 1920s New York.",180));
        catalog.insert(new Book(96,"classic","Don Quixote","Miguel de Cervantes",59,99,true,"The first great novel — a man obsessed with chivalric romances sets out as a knight.",863));
        catalog.insert(new Book(97,"classic","Middlemarch","George Eliot",59,99,true,"A sweeping portrait of a provincial English town and the dreams of those who live in it.",880));
        catalog.insert(new Book(98,"classic","Lolita","Vladimir Nabokov",59,99,false,"A study in unreliable narration, self-deception, and the corrupting power of obsession.",309));
        catalog.insert(new Book(99,"classic","The Brothers Karamazov","Fyodor Dostoevsky",69,119,true,"A passionate investigation of God, free will, and morality through a story of patricide.",796));
        catalog.insert(new Book(100,"classic","Moby-Dick","Herman Melville",59,99,true,"Captain Ahab's obsessive hunt for the white whale — a meditation on obsession, nature, and fate.",635));
        catalog.insert(new Book(101,"classic","Anna Karenina","Leo Tolstoy",69,119,true,"The tragic story of Anna's affair amid strict social norms of imperial Russia.",864));
        catalog.insert(new Book(102,"classic","The Iliad","Homer",49,89,true,"The rage of Achilles and the siege of Troy. The foundation stone of Western literature.",704));
        catalog.insert(new Book(103,"classic","Ulysses","James Joyce",69,109,false,"One day in Dublin through the minds of Leopold Bloom and Stephen Dedalus. The great modernist novel.",730));
        catalog.insert(new Book(104,"classic","Frankenstein","Mary Shelley",49,89,true,"Victor Frankenstein creates life then abandons his creation. A meditation on ambition and responsibility.",280));
        catalog.insert(new Book(105,"classic","Wuthering Heights","Emily Bronte",49,89,true,"Heathcliff and Catherine's passionate destructive love on the wild Yorkshire moors.",348));

        // CO2: Seed the circular linked list carousel with 7 featured books
        for (int fid : new int[]{76, 1, 16, 31, 63, 91, 46}) {
            Book b = catalog.findById(fid);
            if (b != null) carousel.insert(b);
        }

        // CO4: Register demo account in custom hash table
        users.register("demo@granth.com","Demo User","1234");
    }

    // ════════════════════════════════════════════════════════════
    //  UI HELPERS
    // ════════════════════════════════════════════════════════════

    static void banner() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════════════╗");
        System.out.println("  ║       📚  G R A N T H  —  Digital Library           ║");
        System.out.println("  ║          India's Finest Reading Experience           ║");
        System.out.println("  ╚══════════════════════════════════════════════════════╝");
    }

    static void header(String title) {
        System.out.println();
        System.out.println("  ┌──────────────────────────────────────────────────────────────────┐");
        System.out.printf ("  │  📚 GRANTH  ▸  %-51s│%n", Book.trunc(title,51));
        System.out.println("  └──────────────────────────────────────────────────────────────────┘");
        if (currentUser != null)
            System.out.printf("  👤 %s   |   🛒 Cart: %d item(s)%n", currentUser, cart.size());
    }

    static void div() {
        System.out.println("  ──────────────────────────────────────────────────────────────────");
    }

    static int  readInt(String p) {
        System.out.print(p);
        try { return Integer.parseInt(sc.nextLine().trim()); } catch(Exception e){ return -1; }
    }
    static String readStr(String p) { System.out.print(p); return sc.nextLine().trim(); }

    static void printList(List<Book> books) {
        if (books.isEmpty()) { System.out.println("  (no books found)"); return; }
        div();
        int i = 1;
        for (Book b : books) {
            System.out.printf("  %3d. %s%n", i++, b.brief());
            // CO5: Show progress bar for books in progress (HashMap lookup CO4)
            if (progressMap.containsKey(b.id)) {
                int pct = progressMap.get(b.id);
                System.out.printf("       [%s%s] %d%%%n",
                    "█".repeat(pct/5), "░".repeat(20-pct/5), pct);
            }
        }
        div();
        System.out.printf("  %d book(s) listed.%n", books.size());
    }

    static void pause() { System.out.print("\n  [Press ENTER to continue]  "); sc.nextLine(); }

    // ════════════════════════════════════════════════════════════
    //  AUTH PAGES  (mirrors web Sign In / Create Account pages)
    // ════════════════════════════════════════════════════════════

    // CO6: Login — uses CO4 custom hash table with chaining
    static void loginPage() {
        navStack.push("LOGIN");             // CO3: push current page
        header("Sign In");
        System.out.println("  [Demo account: demo@granth.com / password: 1234]\n");
        String email = readStr("  Email    : ");
        String pass  = readStr("  Password : ");
        String[] u   = users.login(email, pass);   // CO4: hash table lookup O(1) avg
        if (u == null) System.out.println("\n  ✗  Invalid credentials.");
        else {
            currentUser  = u[0]; currentEmail = email;
            System.out.println("\n  ✓  Welcome back, " + currentUser + "!  👋");
        }
        pause();
    }

    // CO6: Signup — uses CO4 custom hash table with chaining
    static void signupPage() {
        navStack.push("SIGNUP");            // CO3: push current page
        header("Create Account");
        System.out.println("  Start your literary journey today\n");
        String name  = readStr("  Full Name: ");
        String email = readStr("  Email    : ");
        String pass  = readStr("  Password : ");
        if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            System.out.println("  ✗  Please fill all fields."); pause(); return;
        }


        if (!users.register(email, name, pass)) {   // CO4: hash table insert
            System.out.println("  ✗  Email already registered.");
        } else {
            currentUser = name; currentEmail = email;
            System.out.println("  ✓  Welcome to Granth, " + name + "!  🎉");
        }
        pause();
    }

    static void logout() {
        currentUser = null; currentEmail = null;
        cart.clear();       // CO5: clear LinkedList
        System.out.println("  ✓  Signed out. See you next time! 👋");
        pause();
    }

    // ════════════════════════════════════════════════════════════
    //  HOME PAGE  (mirrors web hero section + genre cards)
    // ════════════════════════════════════════════════════════════

    // CO6: Home page — integrates CO2 carousel + CO4 HashMap genre index
    static void homePage() {
        header("Home");
        System.out.println("  ✦ India's finest digital library\n");
        System.out.println("  Read More. Know More.");
        System.out.println("  Thousands of books — read at your pace or listen on the go.\n");
        System.out.printf ("  %d Genres  |  %d Books  |  Starting Rs.39  |  Read & Audio%n",
            genreNames.size(), catalog.count());

        // CO2: Display circular linked list carousel
        carousel.showFeatured(5);

        div();
        System.out.println("  GENRES:");
        String[] ids = {"mystery","scifi","history","philosophy","biography","selfhelp","classic"};
        for (int i = 0; i < ids.length; i++) {
            // CO1 + CO2: count books per genre via linear search on SLL
            int cnt = catalog.byGenre(ids[i]).size();
            System.out.printf("  %d. %s  %-25s  (%d books)%n",
                i+1, genreIcons.get(ids[i]), genreNames.get(ids[i]), cnt); // CO4: HashMap O(1)
        }
        div();
    }

    // ════════════════════════════════════════════════════════════
    //  GENRE BROWSER  (mirrors web genre cards page)
    // ════════════════════════════════════════════════════════════

    // CO6: Genre browser with full sort menu
    static void genreBrowser() {
        navStack.push("GENRES");            // CO3: push page
        header("Browse by Genre");
        String[] ids = {"mystery","scifi","history","philosophy","biography","selfhelp","classic"};
        for (int i = 0; i < ids.length; i++)
            System.out.printf("  %d. %s  %s%n",
                i+1, genreIcons.get(ids[i]), genreNames.get(ids[i])); // CO4: HashMap O(1)
        System.out.println("  0. Back");
        int ch = readInt("\n  Select genre: ");
        if (ch >= 1 && ch <= ids.length) genrePage(ids[ch-1]);
    }

    // CO6: Individual genre page — mirrors web renderBooks (with all sort options)
    static void genrePage(String genreId) {
        navStack.push("GENRE:"+genreId);    // CO3: push page
        String name = genreNames.get(genreId);   // CO4: HashMap lookup O(1)
        header(genreIcons.get(genreId) + "  " + name);

        // CO1 + CO2: Get books via linear search traversal of SLL
        List<Book> books = catalog.byGenre(genreId);
        System.out.printf("  %d books in this collection.%n%n", books.size());

        System.out.println("  SORT BY:");
        System.out.println("  1. Title A→Z          [CO1: Bubble Sort    O(n²)]");
        System.out.println("  2. Price Low→High     [CO1: Selection Sort O(n²)]");
        System.out.println("  3. Author A→Z         [CO1: Insertion Sort O(n²) / O(n) best]");
        System.out.println("  4. Pages Short→Long   [CO1: Merge Sort     O(n log n)]");
        System.out.println("  5. Price High→Low     [CO1: Quick Sort     O(n log n) avg]");
        System.out.println("  6. Cheapest first     [CO3: Min-Heap Priority Queue]");
        System.out.println("  7. Default (insertion order)");
        int sort = readInt("  Sort choice: ");

        // CO1 + CO3: Apply chosen algorithm
        switch (sort) {
            case 1 -> bubbleSort(books);                          // CO1
            case 2 -> selectionSort(books);                       // CO1
            case 3 -> insertionSort(books);                       // CO1
            case 4 -> mergeSort(books, 0, books.size()-1);        // CO1
            case 5 -> quickSort(books, 0, books.size()-1);        // CO1
            case 6 -> {                                           // CO3: heap extract
                BookMinHeap heap = new BookMinHeap(books.size());
                books.forEach(heap::insert);
                books = heap.drainSorted();
            }
        }

        printList(books);
        bookListActions(books);
    }

    // ════════════════════════════════════════════════════════════
    //  SEARCH PAGE  (mirrors web search/filter functionality)
    // ════════════════════════════════════════════════════════════

    // CO6: Search — CO1 linear and binary search
    static void searchPage() {
        navStack.push("SEARCH");            // CO3: push page
        header("Search Books");
        System.out.println("  1. Search by title / author keyword  [CO1: Linear Search  O(n)]");
        System.out.println("  2. Binary search by exact title      [CO1: Binary Search  O(log n)]");
        System.out.println("  0. Back");
        int ch = readInt("\n  Choice: ");

        if (ch == 1) {
            String kw = readStr("  Keyword: ");
            // CO1 + CO2: Linear search on SLL
            List<Book> res = catalog.byKeyword(kw);
            System.out.printf("%n  Found %d result(s):%n", res.size());
            printList(res);
            bookListActions(res);

        } else if (ch == 2) {
            String title = readStr("  Exact title (case-insensitive): ");
            // CO1: Sort first, then binary search
            List<Book> sorted = catalog.all();
            bubbleSort(sorted);                // CO1: sort required before binary search
            int idx = binarySearch(sorted, title);   // CO1: O(log n)
            if (idx < 0) System.out.println("  ✗  Not found. Use exact title (try keyword search instead).");
            else { System.out.println("  ✓  Found:"); printList(List.of(sorted.get(idx))); bookDetail(sorted.get(idx)); }
        }
    }

    // ════════════════════════════════════════════════════════════
    //  BOOK DETAIL + ACTIONS  (mirrors web book modal)
    // ════════════════════════════════════════════════════════════

    // CO6: Pick a book by list number to open detail view
    static void bookListActions(List<Book> books) {
        if (books.isEmpty()) { pause(); return; }
        System.out.println("  Enter list number to view book, or 0 to go back:");
        int n = readInt("  Choice: ");
        if (n < 1 || n > books.size()) return;
        Book b = books.get(n-1);
        recentQ.enqueue(b.title+" ["+genreNames.get(b.genre)+"]");  // CO3: circular queue
        bookDetail(b);
    }

    // CO6: Book detail — mirrors web book modal
    static void bookDetail(Book b) {
        navStack.push("BOOK:"+b.id);        // CO3: push page
        header("Book Details");
        System.out.printf("  Title  : %s%n", b.title);
        System.out.printf("  Author : %s%n", b.author);
        System.out.printf("  Genre  : %s  %s%n", genreIcons.get(b.genre), genreNames.get(b.genre)); // CO4
        System.out.printf("  Pages  : %d%n", b.pages);
        System.out.printf("  Summary: %s%n", b.summary);
        div();
        System.out.printf("  📖 Read  price : Rs.%d%n", b.readPrice);
        if (b.hasAudio)
            System.out.printf("  🎧 Audio price : Rs.%d%n", b.audioPrice);
        // CO4: Progress lookup from HashMap O(1)
        if (progressMap.containsKey(b.id)) {
            int pct = progressMap.get(b.id);
            System.out.printf("  Progress : [%s%s] %d%%  (Page %d / %d)%n",
                "█".repeat(pct/5), "░".repeat(20-pct/5),
                pct, (int)(pct/100.0*b.pages), b.pages);
        }
        div();
        System.out.println("  1. 📖 Add Read  to Cart  (Rs."+b.readPrice+")");
        if (b.hasAudio)
        System.out.println("  2. 🎧 Add Audio to Cart  (Rs."+b.audioPrice+")");
        System.out.println("  3. ▶  Start Reading / Listening");
        System.out.println("  0. Back");

        int ch = readInt("  Choice: ");
        // CO5: Cart operations on Java LinkedList
        if (ch == 1)              addToCart(b, 0, b.readPrice);
        else if (ch==2 && b.hasAudio) addToCart(b, 1, b.audioPrice);
        else if (ch == 3)         readingView(b);
    }

    // ════════════════════════════════════════════════════════════
    //  CART  (mirrors web cart page)
    // ════════════════════════════════════════════════════════════

    // CO5: Add to cart — CO5 LinkedList with duplicate check O(n)
    static void addToCart(Book b, int type, int price) {
        // CO5: Traverse LinkedList to check for duplicates
        for (int[] item : cart)
            if (item[0]==b.id && item[1]==type) {
                System.out.println("  ✗  Already in cart: "+b.title); pause(); return;
            }
        cart.addLast(new int[]{b.id, type, price});  // CO5: LinkedList addLast O(1)
        System.out.println("  ✓  Added: "+b.title+(type==1?" (Audio)":" (Read)"));
        pause();
    }

    // CO6: Cart page — mirrors web cart view
    static void cartPage() {
        navStack.push("CART");              // CO3: push page
        header("My Cart  🛒");

        if (cart.isEmpty()) {               // CO5: LinkedList isEmpty O(1)
            System.out.println("  Your cart is empty. Browse genres to add books!"); pause(); return;
        }

        div();
        int i = 1;
        // CO5: Traverse LinkedList to display items O(n)
        for (int[] item : cart) {
            Book b = catalog.findById(item[0]);  // CO2: SLL search O(n)
            System.out.printf("  %2d. %-44s | %-9s | Rs.%d%n",
                i++, Book.trunc(b.title,44), item[1]==1?"🎧 Audio":"📖 Read", item[2]);
        }
        div();
        // CO5: Compute subtotal traversing LinkedList O(n)
        int sub = cart.stream().mapToInt(x -> x[2]).sum();
        int tax = (int)Math.round(sub * 0.18);
        System.out.printf("  Subtotal (%d items)  : Rs.%d%n", cart.size(), sub);
        System.out.printf("  GST (18%%)            : Rs.%d%n", tax);
        System.out.printf("  ─────────────────────────────%n");
        System.out.printf("  TOTAL               : Rs.%d%n%n", sub+tax);

        System.out.println("  1. Remove an item");
        System.out.println("  2. Proceed to Checkout →");
        System.out.println("  0. Back");

        int ch = readInt("  Choice: ");
        if (ch == 1) {
            int idx = readInt("  Remove item number (1-"+cart.size()+"): ") - 1;
            if (idx>=0 && idx<cart.size()) {
                cart.remove(idx);   // CO5: LinkedList remove O(n)
                System.out.println("  ✓  Item removed.");
            } else System.out.println("  ✗  Invalid number.");
            pause();
        } else if (ch == 2) {
            checkoutPage();
        }
    }

    // CO6: Checkout — CO3 Queue for sequential order processing
    static void checkoutPage() {
        navStack.push("CHECKOUT");          // CO3: push page
        header("Checkout  💳");
        System.out.println("  Processing your order...\n");

        // CO3: Enqueue all cart items for sequential processing
        for (int[] item : cart) {
            Book b = catalog.findById(item[0]);   // CO2: SLL search
            String key   = b.id + ":" + (item[1]==0 ? "read" : "audio");
            String label = b.title + " (" + (item[1]==0 ? "📖 Read" : "🎧 Audio") + ")";
            checkoutQ.enqueue(label);          // CO3: enqueue O(1)
            purchased.put(key, true);          // CO4: HashMap put O(1)
        }

        System.out.println("  Unlocking items:");
        while (!checkoutQ.isEmpty())          // CO3: dequeue O(1) each
            System.out.println("  ✓  " + checkoutQ.dequeue());

        cart.clear();                         // CO5: clear LinkedList
        System.out.println("\n  🎉  Payment successful! Books are now unlocked.");
        System.out.println("  You can start reading from any genre page.");
        pause();
    }

    // ════════════════════════════════════════════════════════════
    //  READING VIEW  (mirrors web reading/audio view)
    // ════════════════════════════════════════════════════════════

    // CO6: Reading view — mirrors web openReadingView
    static void readingView(Book b) {
        if (currentUser == null) {
            System.out.println("  ✗  Please sign in to read books."); pause(); return;
        }
        // CO4: Check purchase records in HashMap O(1)
        boolean ownRead  = purchased.getOrDefault(b.id+":read",  false);
        boolean ownAudio = purchased.getOrDefault(b.id+":audio", false);
        if (!ownRead && !ownAudio) {
            System.out.println("  ✗  Book not purchased.");
            System.out.println("  → Add to cart and checkout to unlock reading."); pause(); return;
        }

        navStack.push("READING:"+b.id);     // CO3: push page
        header("📖 Reading: " + b.title);
        System.out.println("  Author  : " + b.author);
        System.out.println("  Pages   : " + b.pages);
        System.out.println("  Format  : " + (ownRead?"📖 Read ":"") + (ownAudio?"🎧 Audio":""));
        div();
        System.out.println("  ── EXCERPT ──");
        System.out.println("  " + b.summary);
        System.out.println("  [ ... continue reading the full book ... ]");
        div();

        // CO4: Get current progress from HashMap O(1)
        int curPct = progressMap.getOrDefault(b.id, 0);
        System.out.printf("  Current progress: [%s%s] %d%% (Page %d / %d)%n",
            "█".repeat(curPct/5), "░".repeat(20-curPct/5),
            curPct, (int)(curPct/100.0*b.pages), b.pages);

        int newPct = readInt("  Update progress % (0-100, or -1 to skip): ");
        if (newPct >= 0 && newPct <= 100) {
            progressMap.put(b.id, newPct);   // CO4: HashMap put O(1)
            System.out.println("  ✓  Progress saved: " + newPct + "%");
        }

        // CO2: Add entry to doubly linked list reading history
        history.add(b.title + " by " + b.author +
            "  [" + new java.util.Date().toString().substring(0,16) + "]");
        System.out.println("  ✓  Added to reading history (DLL).");
        pause();
    }

    // ════════════════════════════════════════════════════════════
    //  TRACKER PAGE  (mirrors web reading tracker page)
    // ════════════════════════════════════════════════════════════

    // CO6: Reading tracker — mirrors web trackerPage
    static void trackerPage() {
        navStack.push("TRACKER");           // CO3: push page
        header("My Reading Tracker  📊");

        if (currentUser == null) {
            System.out.println("  Please sign in to view your tracker."); pause(); return;
        }

        if (progressMap.isEmpty()) {
            System.out.println("  No reading progress yet. Start reading a book!");
        } else {
            div();
            System.out.printf("  %-44s %-22s %s%n","Book","Progress Bar","%");
            div();
            // CO4: Iterate HashMap entries – O(n)
            for (Map.Entry<Integer,Integer> e : progressMap.entrySet()) {
                Book b = catalog.findById(e.getKey());  // CO2: SLL search
                if (b == null) continue;
                int pct  = e.getValue();
                int page = (int)(pct/100.0*b.pages);
                System.out.printf("  %-44s [%s%s] %3d%%%s (p.%d/%d)%n",
                    Book.trunc(b.title,44), "█".repeat(pct/5), "░".repeat(20-pct/5),
                    pct, pct==100?" ✅":"", page, b.pages);
            }
            div();
        }

        System.out.println("  1. Update progress for a book");
        System.out.println("  2. Reading history — newest first  (CO2: DLL forward)");
        System.out.println("  3. Reading history — oldest first  (CO2: DLL reverse)");
        System.out.println("  4. Recently viewed books           (CO3: Circular Queue)");
        System.out.println("  0. Back");

        int ch = readInt("\n  Choice: ");
        switch (ch) {
            case 1 -> {
                int id = readInt("  Book ID: ");
                Book b = catalog.findById(id);  // CO2: SLL O(n)
                if (b==null) { System.out.println("  ✗  Book not found."); break; }
                int pct = readInt("  Progress % (0-100): ");
                if (pct>=0 && pct<=100) { progressMap.put(id,pct); System.out.println("  ✓  Updated to "+pct+"%"); } // CO4
            }
            case 2 -> { header("History — Newest First"); history.printForward(); }   // CO2: DLL forward
            case 3 -> { header("History — Oldest First"); history.printReverse(); }   // CO2: DLL reverse
            case 4 -> { header("Recently Viewed (Circular Queue)"); recentQ.print(); } // CO3: circular queue
        }
        pause();
    }

    // ════════════════════════════════════════════════════════════
    //  DS EXPLORER  (educational: shows all DS in action live)
    // ════════════════════════════════════════════════════════════

    // CO6: DS Explorer — demonstrates every CO live with real data
    static void dsExplorer() {
        navStack.push("DS_EXPLORER");
        header("Data Structures Explorer  🔬");
        System.out.println("  Every DS used in this application shown live:\n");
        System.out.println("  1. Catalog stats          (CO2: Singly Linked List)");
        System.out.println("  2. Cycle detection demo   (CO2: Floyd's Algorithm)");
        System.out.println("  3. Featured carousel      (CO2: Circular Linked List)");
        System.out.println("  4. Navigation stack       (CO3: Array-based Stack)");
        System.out.println("  5. Recently viewed        (CO3: Circular Queue)");
        System.out.println("  6. Genre HashMap          (CO4: Hash Table)");
        System.out.println("  7. Sorting comparison     (CO1: All 5 algorithms)");
        System.out.println("  8. Min-Heap cheapest 10   (CO3: Priority Queue)");
        System.out.println("  9. Reading history        (CO2: Doubly Linked List)");
        System.out.println("  0. Back");

        int ch = readInt("\n  Choice: ");
        switch (ch) {
            case 1 -> {
                header("CO2: Singly Linked List — Book Catalog");
                System.out.println("  Structure: head → Node(Book) → Node(Book) → ... → null");
                System.out.printf ("  Total nodes: %d  |  Cycle detected: %b%n",
                    catalog.count(), catalog.hasCycle());
                System.out.println("  Operations: insert-tail O(n), delete O(n), search O(n), traverse O(n)");
                System.out.println("\n  First 5 nodes (head traversal):");
                List<Book> sample = catalog.all();
                for (int i=0; i<Math.min(5,sample.size()); i++)
                    System.out.printf("  Node[%d]: id=%-3d  title=%s%n",
                        i, sample.get(i).id, sample.get(i).title);
            }
            case 2 -> {
                header("CO2: Floyd's Cycle Detection Algorithm");
                System.out.println("  Slow pointer: moves 1 step per iteration");
                System.out.println("  Fast pointer: moves 2 steps per iteration");
                System.out.println("  If they meet → cycle exists | If fast reaches null → no cycle");
                System.out.println("  Time: O(n)  |  Space: O(1)");
                System.out.println("  Catalog has cycle: " + catalog.hasCycle() +
                    "  (Expected false — proper SLL)");
            }
            case 3 -> {
                header("CO2: Circular Linked List — Featured Carousel");
                carousel.showFeatured(carousel.size);
                System.out.println("\n  tail.next == head  (circular — no null terminator)");
                System.out.println("  Insert O(1) with tail pointer  |  Traverse O(n)");
            }
            case 4 -> {
                header("CO3: Array-based Navigation Stack (LIFO)");
                System.out.println("  Stack depth : " + navStack.size());
                System.out.println("  Top of stack: " + navStack.peek());
                System.out.println("  Push O(1)  |  Pop O(1)  |  Peek O(1)");
                System.out.println("  Every page navigation pushes to this stack (like browser back button).");
            }
            case 5 -> {
                header("CO3: Circular Queue — Recently Viewed (capacity 5)");
                recentQ.print();
                System.out.println("\n  front/rear pointers wrap with modulo → no shifting needed.");
                System.out.println("  Oldest entry overwritten when capacity exceeded.");
                System.out.println("  Enqueue O(1)  |  Traverse O(n)");
            }
            case 6 -> {
                header("CO4: HashMap — Genre Index (Custom Hash Table)");
                System.out.printf("  %-15s  %-25s  %s%n","Key (genre id)","Genre Name","Icon");
                div();
                // CO4: Iterate HashMap entries
                for (String key : genreNames.keySet())
                    System.out.printf("  %-15s  %-25s  %s%n", key, genreNames.get(key), genreIcons.get(key));
                System.out.println("\n  User store uses CUSTOM hash table with chaining.");
                System.out.println("  Hash function: polynomial rolling hash h = h*31+c");
                System.out.println("  Lookup O(1) avg  |  Worst O(n) with many collisions");
            }
            case 7 -> {
                header("CO1: Sorting Algorithms — Philosophy (15 books)");
                List<Book> src = catalog.byGenre("philosophy");
                System.out.println("\n  [Bubble Sort — title A→Z  O(n²)]");
                List<Book> b1=new ArrayList<>(src); bubbleSort(b1);
                b1.forEach(b -> System.out.println("    " + b.title));
                System.out.println("\n  [Selection Sort — price low→high  O(n²)]");
                List<Book> b2=new ArrayList<>(src); selectionSort(b2);
                b2.forEach(b -> System.out.printf("    Rs.%-3d  %s%n",b.readPrice,b.title));
                System.out.println("\n  [Insertion Sort — author A→Z  O(n²)/O(n)]");
                List<Book> b3=new ArrayList<>(src); insertionSort(b3);
                b3.forEach(b -> System.out.printf("    %-24s  %s%n",b.author,b.title));
                System.out.println("\n  [Merge Sort — pages short→long  O(n log n)]");
                List<Book> b4=new ArrayList<>(src); mergeSort(b4,0,b4.size()-1);
                b4.forEach(b -> System.out.printf("    p.%-4d  %s%n",b.pages,b.title));
                System.out.println("\n  [Quick Sort — price high→low  O(n log n) avg]");
                List<Book> b5=new ArrayList<>(src); quickSort(b5,0,b5.size()-1);
                b5.forEach(b -> System.out.printf("    Rs.%-3d  %s%n",b.readPrice,b.title));
            }
            case 8 -> {
                header("CO3: Min-Heap Priority Queue — 10 Cheapest Books");
                List<Book> all = catalog.all();
                BookMinHeap heap = new BookMinHeap(all.size());
                all.forEach(heap::insert);          // CO3: O(n log n) total inserts
                System.out.println("  Extracting min prices (heapify-down O(log n) each):\n");
                for (int i=1; i<=10 && !heap.isEmpty(); i++) {
                    Book b = heap.extractMin();
                    System.out.printf("  %2d. Rs.%-3d  %s  by %s%n",i,b.readPrice,b.title,b.author);
                }
            }
            case 9 -> {
                header("CO2: Doubly Linked List — Reading History");
                System.out.println("  Forward (newest→oldest):");
                history.printForward();              // CO2: DLL forward traverse
                System.out.println("\n  Structure: head ⟷ Node ⟷ Node ⟷ ... ⟷ tail");
                System.out.println("  Each node has prev + next pointer.");
                System.out.println("  Insert O(1) at head  |  Traverse O(n) both directions");
            }
        }
        pause();
    }

    // ════════════════════════════════════════════════════════════
    //  MAIN MENU  (mirrors web navbar — same options as web app)
    // ════════════════════════════════════════════════════════════

    // CO6: Main application loop — integrates ALL data structures
    public static void main(String[] args) {
        loadData();     // CO2: build SLL catalog; CO4: init HashMaps
        banner();
        System.out.printf("%n  105 books · 7 genres · E-Book & Audiobook · Tracker & Cart%n");
        System.out.println("  DS used: SLL · DLL · CLL · Stack · Queue · CircQueue · Heap · HashMap");
        pause();

        while (true) {
            homePage();     // CO2: SLL + CLL carousel; CO4: HashMap genre index

            System.out.println("  MAIN MENU:");
            System.out.println("  1. 📚  Browse by Genre");
            System.out.println("  2. 🔍  Search Books");
            System.out.printf ("  3. 🛒  My Cart           (%d item%s)%n",
                cart.size(), cart.size()==1?"":"s");
            System.out.println("  4. 📊  Reading Tracker");
            System.out.println("  5. 🔬  DS Explorer       (all DS demonstrated live)");
            if (currentUser == null) {
                System.out.println("  6. 🔐  Sign In");
                System.out.println("  7. ✨  Create Account");
            } else {
                System.out.println("  6. 👤  " + currentUser + "  (signed in)");
                System.out.println("  7. 🚪  Sign Out");
            }
            System.out.println("  0. 🚪  Exit");
            div();

            int ch = readInt("  Your choice: ");
            switch (ch) {
                case 1 -> genreBrowser();   // CO1 sort + CO2 SLL + CO3 stack/heap + CO4 HashMap
                case 2 -> searchPage();      // CO1 linear/binary + CO2 SLL + CO3 stack
                case 3 -> cartPage();        // CO5 LinkedList + CO3 Queue + CO4 HashMap
                case 4 -> trackerPage();     // CO4 HashMap + CO2 DLL + CO3 CircQueue
                case 5 -> dsExplorer();      // all COs demonstrated
                case 6 -> { if (currentUser==null) loginPage(); }     // CO4 hash table
                case 7 -> { if (currentUser==null) signupPage(); else logout(); } // CO4 / CO5
                case 0 -> {
                    System.out.println("\n  Thank you for using Granth! Happy Reading 📖\n");
                    sc.close(); System.exit(0);
                }
                default -> System.out.println("  ✗  Invalid option. Please try again.");
            }
        }
    }
}