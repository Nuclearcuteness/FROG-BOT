package p077I7;

import java.io.File;
import java.io.IOException;
import p195W6.AbstractC5444k;

/* renamed from: I7.a */
/* loaded from: classes.dex */
public final class C1793a {

    /* renamed from: a */
    public static final C1793a f6370a = new C1793a();

    /* renamed from: a */
    public final void m3866a(File file) {
        AbstractC5444k.m9028h(file, "file");
        if (file.delete() || !file.exists()) {
            return;
        }
        throw new IOException("failed to delete " + file);
    }

    /* renamed from: b */
    public final void m3867b(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            throw new IOException("not a readable directory: " + file);
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                m3867b(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete " + file2);
            }
        }
    }

    /* renamed from: c */
    public final boolean m3868c(File file) {
        AbstractC5444k.m9028h(file, "file");
        return file.exists();
    }

    /* renamed from: d */
    public final void m3869d(File file, File file2) {
        AbstractC5444k.m9028h(file, "from");
        AbstractC5444k.m9028h(file2, "to");
        m3866a(file2);
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException("failed to rename " + file + " to " + file2);
    }

    public final String toString() {
        return "FileSystem.SYSTEM";
    }
}
