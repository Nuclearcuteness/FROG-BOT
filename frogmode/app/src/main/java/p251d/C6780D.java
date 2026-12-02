package p251d;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: d.D */
/* loaded from: classes.dex */
public final class C6780D extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f27207n;

    /* renamed from: o */
    public final /* synthetic */ C6786J f27208o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6780D(C6786J c6786j, int i8) {
        super(0);
        this.f27207n = i8;
        this.f27208o = c6786j;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f27207n) {
            case 0:
                this.f27208o.m12113c();
                break;
            default:
                this.f27208o.m12112b();
                break;
        }
        return C0900B.f3255a;
    }
}
