public class MutithreadingDownloadmULTIPLEsIMULATIONS {
    static class FileDownloader implements Runnable {
        private String fileName;

        public FileDownloader(String fileName) {
            this.fileName = fileName;

        }

        @override
        public void run() {
            System.out.println("start downloading: " + fileName);
            for (int i = 1; i <= 10; i++) {
                try {
                    Thread.sleep(500);

                } catch (InterruptedException e) {
                    System.out.println(e);
                    return;

                }
                System.out.println(fileName + "progress: " + (i * 10) + "%");
            }
            System.out.println("Download complete" + fileName);
        }

    }

    public static void main(String[] args){
        Thread t1= new Thread(new FileDownloader("File-A.pdf"));
        Thread t2= new Thread(new FileDownloader("File-B.mp3"));
        Thread t3= new Thread(new FileDownloader("File-C.docx"));
        System.out.println("Started downloading all files....");
        t1.start();
        t2.start();
        t3.start();

        try{
            t1.join();
            t2.join();
            t3.join();
        }
        catch(InterruptedException e){
            System.out.println("Download wa interrupted");
        }
System.out.println("finished downloading");
    }
}