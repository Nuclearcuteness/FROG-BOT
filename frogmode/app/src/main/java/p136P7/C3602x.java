package p136P7;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import p100L4.C2792A;
import p195W6.AbstractC5444k;

/* renamed from: P7.x */
/* loaded from: classes.dex */
public final class C3602x extends C3601w {
    /* renamed from: k */
    public static Long m6689k(FileTime fileTime) {
        long millis;
        millis = fileTime.toMillis();
        Long valueOf = Long.valueOf(millis);
        if (millis != 0) {
            return valueOf;
        }
        return null;
    }

    @Override // p136P7.C3601w, p136P7.AbstractC3594p
    /* renamed from: f */
    public final C3593o mo6618f(C3565A c3565a) {
        C3565A c3565a2;
        AbstractC5444k.m9028h(c3565a, "path");
        Path m6554f = c3565a.m6554f();
        try {
            BasicFileAttributes readAttributes = Files.readAttributes(m6554f, (Class<BasicFileAttributes>) BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            Path readSymbolicLink = readAttributes.isSymbolicLink() ? Files.readSymbolicLink(m6554f) : null;
            boolean isRegularFile = readAttributes.isRegularFile();
            boolean isDirectory = readAttributes.isDirectory();
            if (readSymbolicLink != null) {
                String str = C3565A.f12929n;
                c3565a2 = C2792A.m5111q(readSymbolicLink.toString());
            } else {
                c3565a2 = null;
            }
            Long valueOf = Long.valueOf(readAttributes.size());
            FileTime creationTime = readAttributes.creationTime();
            Long m6689k = creationTime != null ? m6689k(creationTime) : null;
            FileTime lastModifiedTime = readAttributes.lastModifiedTime();
            Long m6689k2 = lastModifiedTime != null ? m6689k(lastModifiedTime) : null;
            FileTime lastAccessTime = readAttributes.lastAccessTime();
            return new C3593o(isRegularFile, isDirectory, c3565a2, valueOf, m6689k, m6689k2, lastAccessTime != null ? m6689k(lastAccessTime) : null);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }

    @Override // p136P7.C3601w
    /* renamed from: j */
    public final void mo6688j(C3565A c3565a, C3565A c3565a2) {
        AbstractC5444k.m9028h(c3565a, "source");
        AbstractC5444k.m9028h(c3565a2, "target");
        try {
            Files.move(c3565a.m6554f(), c3565a2.m6554f(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        } catch (NoSuchFileException e3) {
            throw new FileNotFoundException(e3.getMessage());
        }
    }

    @Override // p136P7.C3601w
    public final String toString() {
        return "NioSystemFileSystem";
    }
}
