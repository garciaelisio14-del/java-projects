import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.io.IOException;
import java.util.Set;

public class File011 {
    public static void main(String[] args) {
        Path path = Paths.get("/home/elisiogarcia/Documentos/NOVA/EVE/EVE-COMM-VM-112/EVE-COMM-VM-112");

        try {
            /** DOS
            DosFileAttributes atr = Files.readAttributes(path, DosFileAttributes.class);
            System.out.println(atr.isReadOnly());
            System.out.println(atr.isHidden());
            System.out.println(atr.isSystem());
            System.out.println(atr.isArchive());
            System.out.println(atr.isOther());
            System.out.println(atr.isDirectory());
            System.out.println(atr.isRegularFile());
            System.out.println(atr.isSymbolicLink()); **/
            //Files.setAttribute(path,"dos:hidden", true);

            // POSIX - Portable Operating System Interface For Unix;
           // PosixFileAttributes atr = Files.readAttributes(path, PosixFileAttributes.class);
            //System.out.println(atr.owner().getName() + " --- " + atr.group() + " --- " + PosixFilePermissions.toString(atr.permissions()));

           /** Set<PosixFilePermission> perm = PosixFilePermissions.fromString("rw-");
            FileAttribute<Set<PosixFilePermission>> atr = PosixFilePermissions.asFileAttribute(perm);
            Files.setPosixFilePermissions(path,perm); **/

           /** Arquivo definidos pelo usuario
           UserDefinedFileAttributeView view = Files.getFileAttributeView(path, UserDefinedFileAttributeView.class);
           String name = " user.minetype ";
            ByteBuffer buf = ByteBuffer.allocate(view.size(name));
            view.read(name, buf);
            buf.flip();
            String value = Charset.defaultCharset().decode(buf).toString();
            System.out.println(" ---- " + name + " ---- " + buf + " ----- " + value);
            **/
           FileStore st = Files.getFileStore(path);
           long total = st.getTotalSpace() / 1024;
           long used = (st.getTotalSpace() - st.getUnallocatedSpace()) / 1024;
           long avaid = st.getUsableSpace() / 1024;
           System.out.println(" Espaço total : " + total + ".");
           System.out.println(" Espaço usado : " + used + ".");
           System.out.println(" Restante do espaço : " + avaid + ".");
        } catch (UnsupportedOperationException e){
            System.out.println("Erro ao acessar arquivo: " + e.getMessage());
        }catch (IOException e) {
            System.out.println("Erro ao acessar arquivo: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
