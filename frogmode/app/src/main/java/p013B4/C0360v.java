package p013B4;

import java.io.File;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;

/* renamed from: B4.v */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0360v extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public static final C0360v f1240u = new C0360v(1, File.class, "isFile", "isFile()Z", 0);

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        File file = (File) obj;
        AbstractC5444k.m9028h(file, "p0");
        return Boolean.valueOf(file.isFile());
    }
}
