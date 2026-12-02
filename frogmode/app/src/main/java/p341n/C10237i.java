package p341n;

import p241b7.AbstractC6437i;
import p358p.C10438c1;

/* renamed from: n.i */
/* loaded from: classes3.dex */
public final class C10237i extends AbstractC6437i {

    /* renamed from: A */
    public boolean f43676A;

    /* renamed from: B */
    public int f43677B;

    /* renamed from: C */
    public final /* synthetic */ Object f43678C;

    /* renamed from: z */
    public final /* synthetic */ int f43679z = 0;

    public C10237i(C10238j c10238j) {
        super(14);
        this.f43678C = c10238j;
        this.f43676A = false;
        this.f43677B = 0;
    }

    @Override // p394t1.InterfaceC10921Q
    /* renamed from: a */
    public final void mo1264a() {
        switch (this.f43679z) {
            case 0:
                int i8 = this.f43677B + 1;
                this.f43677B = i8;
                C10238j c10238j = (C10238j) this.f43678C;
                if (i8 == c10238j.f43680a.size()) {
                    AbstractC6437i abstractC6437i = c10238j.f43683d;
                    if (abstractC6437i != null) {
                        abstractC6437i.mo1264a();
                    }
                    this.f43677B = 0;
                    this.f43676A = false;
                    c10238j.f43684e = false;
                    break;
                }
                break;
            default:
                if (!this.f43676A) {
                    ((C10438c1) this.f43678C).f44423a.setVisibility(this.f43677B);
                    break;
                }
                break;
        }
    }

    @Override // p241b7.AbstractC6437i, p394t1.InterfaceC10921Q
    /* renamed from: b */
    public void mo1265b() {
        switch (this.f43679z) {
            case 1:
                this.f43676A = true;
                break;
        }
    }

    @Override // p241b7.AbstractC6437i, p394t1.InterfaceC10921Q
    /* renamed from: d */
    public final void mo1266d() {
        switch (this.f43679z) {
            case 0:
                if (!this.f43676A) {
                    this.f43676A = true;
                    AbstractC6437i abstractC6437i = ((C10238j) this.f43678C).f43683d;
                    if (abstractC6437i != null) {
                        abstractC6437i.mo1266d();
                        break;
                    }
                }
                break;
            default:
                ((C10438c1) this.f43678C).f44423a.setVisibility(0);
                break;
        }
    }

    public C10237i(C10438c1 c10438c1, int i8) {
        super(14);
        this.f43678C = c10438c1;
        this.f43677B = i8;
        this.f43676A = false;
    }
}
