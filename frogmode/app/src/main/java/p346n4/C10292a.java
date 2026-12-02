package p346n4;

import java.io.File;
import p380r4.C10786m;

/* renamed from: n4.a */
/* loaded from: classes.dex */
public final class C10292a implements InterfaceC10293b {

    /* renamed from: a */
    public final boolean f43952a;

    public C10292a(boolean z8) {
        this.f43952a = z8;
    }

    @Override // p346n4.InterfaceC10293b
    /* renamed from: a */
    public final String mo16420a(Object obj, C10786m c10786m) {
        File file = (File) obj;
        if (!this.f43952a) {
            return file.getPath();
        }
        return file.getPath() + ':' + file.lastModified();
    }
}
