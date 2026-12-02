package p136P7;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import p050F6.AbstractC1153v;
import p195W6.AbstractC5444k;

/* renamed from: P7.w */
/* loaded from: classes.dex */
public class C3601w extends AbstractC3594p {
    @Override // p136P7.AbstractC3594p
    /* renamed from: a */
    public final void mo6616a(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File m6553e = c3565a.m6553e();
        if (m6553e.delete() || !m6553e.exists()) {
            return;
        }
        throw new IOException("failed to delete " + c3565a);
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: d */
    public final List mo6617d(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "dir");
        File m6553e = c3565a.m6553e();
        String[] list = m6553e.list();
        if (list == null) {
            if (m6553e.exists()) {
                throw new IOException("failed to list " + c3565a);
            }
            throw new FileNotFoundException("no such file: " + c3565a);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            AbstractC5444k.m9025e(str);
            arrayList.add(c3565a.m6552d(str));
        }
        AbstractC1153v.m2356s0(arrayList);
        return arrayList;
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: f */
    public C3593o mo6618f(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "path");
        File m6553e = c3565a.m6553e();
        boolean isFile = m6553e.isFile();
        boolean isDirectory = m6553e.isDirectory();
        long lastModified = m6553e.lastModified();
        long length = m6553e.length();
        if (isFile || isDirectory || lastModified != 0 || length != 0 || m6553e.exists()) {
            return new C3593o(isFile, isDirectory, null, Long.valueOf(length), null, Long.valueOf(lastModified), null);
        }
        return null;
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: g */
    public final C3600v mo6619g(C3565A c3565a) {
        return new C3600v(new RandomAccessFile(c3565a.m6553e(), "r"));
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: h */
    public final InterfaceC3573I mo6620h(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "file");
        return AbstractC3580b.m6630h(c3565a.m6553e());
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: i */
    public final InterfaceC3575K mo6621i(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "file");
        return AbstractC3580b.m6632j(c3565a.m6553e());
    }

    /* renamed from: j */
    public void mo6688j(C3565A c3565a, C3565A c3565a2) {
        AbstractC5444k.m9028h(c3565a, "source");
        AbstractC5444k.m9028h(c3565a2, "target");
        if (c3565a.m6553e().renameTo(c3565a2.m6553e())) {
            return;
        }
        throw new IOException("failed to move " + c3565a + " to " + c3565a2);
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
