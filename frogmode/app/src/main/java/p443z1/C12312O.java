package p443z1;

import java.io.File;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: z1.O */
/* loaded from: classes.dex */
public final class C12312O extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public static final C12312O f52037n = new C12312O(1);

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        File file = (File) obj;
        AbstractC5444k.m9028h(file, "it");
        String absolutePath = file.getCanonicalFile().getAbsolutePath();
        AbstractC5444k.m9027g(absolutePath, "file.canonicalFile.absolutePath");
        return new C12332e0(absolutePath);
    }
}
