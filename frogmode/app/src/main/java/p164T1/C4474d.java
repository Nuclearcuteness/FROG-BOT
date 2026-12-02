package p164T1;

import p172U1.C4673Y;
import p172U1.InterfaceC4680c0;
import p199X1.InterfaceC5627j;
import p199X1.InterfaceC5634q;
import p396t3.C11100o1;

/* renamed from: T1.d */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4474d implements InterfaceC5634q, InterfaceC5627j {

    /* renamed from: m */
    public final /* synthetic */ int f17299m;

    /* renamed from: n */
    public final /* synthetic */ C4673Y f17300n;

    public /* synthetic */ C4474d(C4673Y c4673y, int i8) {
        this.f17299m = i8;
        this.f17300n = c4673y;
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        ((C11100o1) obj).mo5710g(this.f17300n);
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
        switch (this.f17299m) {
            case 0:
                interfaceC4680c0.mo6200O(this.f17300n);
                break;
            case 1:
                interfaceC4680c0.mo6200O(this.f17300n);
                break;
            default:
                interfaceC4680c0.mo6200O(this.f17300n);
                break;
        }
    }
}
