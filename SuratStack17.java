public class SuratStack17 {
    Surat17[] stack;
    int size, top;

    public SuratStack17(int size) {
        this.size = size;
        stack = new Surat17[size];
        top = -1;
    }

    public boolean isFull() {
        return top == size - 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void push(Surat17 surat17) {
        if (!isFull()) {
            stack[++top] = surat17;
            System.out.println("Surat berhasil dimasukkan.");
        } else {
            System.out.println("Stack penuh. Tidak bisa menambah surat.");
        }
    }

    public Surat17 pop() {
        if (!isEmpty()) {
            return stack[top--];
        } else {
            System.out.println("Tidak ada surat untuk diproses.");
            return null;
        }
    }

    public Surat17 peek() {
        if (!isEmpty()) {
            return stack[top];
        } else {
            System.out.println("Stack kosong.");
            return null;
        }
    }

    public void cariSurat(String nama) {
        boolean ditemukan = false;
        for (int i = 0; i <= top; i++) {
            if (stack[i].namaMahasiswa.equalsIgnoreCase(nama)) {
                System.out.println("Surat ditemukan:");
                System.out.println("ID: " + stack[i].idSurat + ", Nama: " + stack[i].namaMahasiswa + ", Kelas: " 
                + stack[i].kelas + ", Jenis Izin: " + stack[i].jenisIzin + ", Durasi: " + stack[i].durasi + " hari");
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Surat atas nama " + nama + " tidak ditemukan.");
        }
    }
}
