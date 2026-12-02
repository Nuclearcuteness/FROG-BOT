package p247c4;

import java.util.HashMap;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;

/* renamed from: c4.w */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6514w implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f26303m;

    /* renamed from: n */
    public final /* synthetic */ C6516y f26304n;

    public /* synthetic */ C6514w(C6516y c6516y, int i8) {
        this.f26303m = i8;
        this.f26304n = c6516y;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        HashMap hashMap = (HashMap) obj;
        switch (this.f26303m) {
            case 0:
                this.f26304n.m11440b(hashMap);
                break;
            default:
                this.f26304n.m11439a(hashMap);
                break;
        }
        return C0900B.f3255a;
    }
}
