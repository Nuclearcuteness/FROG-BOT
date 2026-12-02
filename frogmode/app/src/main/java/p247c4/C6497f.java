package p247c4;

import java.util.HashMap;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;

/* renamed from: c4.f */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6497f implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f26227m;

    /* renamed from: n */
    public final /* synthetic */ C6499h f26228n;

    public /* synthetic */ C6497f(C6499h c6499h, int i8) {
        this.f26227m = i8;
        this.f26228n = c6499h;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        HashMap hashMap = (HashMap) obj;
        switch (this.f26227m) {
            case 0:
                this.f26228n.m11349b(hashMap);
                break;
            default:
                this.f26228n.m11348a(hashMap);
                break;
        }
        return C0900B.f3255a;
    }
}
