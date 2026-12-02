package p270f2;

import p172U1.C4719w;

/* renamed from: f2.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7118c implements InterfaceC7145p0 {

    /* renamed from: a */
    public final /* synthetic */ int f28645a;

    /* renamed from: b */
    public final /* synthetic */ C7122e f28646b;

    public /* synthetic */ C7118c(C7122e c7122e, int i8) {
        this.f28645a = i8;
        this.f28646b = c7122e;
    }

    @Override // p270f2.InterfaceC7145p0
    public final void run() {
        switch (this.f28645a) {
            case 0:
                C7122e c7122e = this.f28646b;
                if (!c7122e.f28653p.isEmpty()) {
                    c7122e.f28659v = true;
                    break;
                } else {
                    InterfaceC7100L interfaceC7100L = c7122e.f28656s;
                    interfaceC7100L.getClass();
                    ((AbstractC7114a) interfaceC7100L).mo12434j();
                    AbstractC7128h.m12463c();
                    break;
                }
            case 1:
                C7122e c7122e2 = this.f28646b;
                c7122e2.f28658u++;
                c7122e2.m12459o();
                break;
            default:
                C7122e c7122e3 = this.f28646b;
                C4719w c4719w = c7122e3.f28657t;
                if (c4719w != null) {
                    c4719w.m7817a();
                }
                c7122e3.f28653p.clear();
                break;
        }
    }
}
