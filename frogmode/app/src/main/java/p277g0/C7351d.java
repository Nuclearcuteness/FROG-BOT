package p277g0;

import java.util.Arrays;
import java.util.HashMap;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p384s.C10812C;

/* renamed from: g0.d */
/* loaded from: classes3.dex */
public final class C7351d extends C7350c {

    /* renamed from: o */
    public final C7350c f30157o;

    /* renamed from: p */
    public boolean f30158p;

    public C7351d(int i8, C7358k c7358k, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, C7350c c7350c) {
        super(i8, c7358k, interfaceC5042c, interfaceC5042c2);
        this.f30157o = c7350c;
        c7350c.mo12685k();
    }

    @Override // p277g0.C7350c, p277g0.AbstractC7354g
    /* renamed from: c */
    public final void mo12678c() {
        if (this.f30165c) {
            return;
        }
        super.mo12678c();
        if (this.f30158p) {
            return;
        }
        this.f30158p = true;
        this.f30157o.mo12686l();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0066 A[Catch: all -> 0x0058, TryCatch #0 {all -> 0x0058, blocks: (B:11:0x0020, B:13:0x0025, B:16:0x002a, B:21:0x0044, B:23:0x004c, B:24:0x005e, B:26:0x0066, B:27:0x006b, B:29:0x008c, B:30:0x00a2, B:39:0x00b4, B:42:0x00ca, B:44:0x00ba, B:45:0x009f, B:46:0x0050, B:47:0x005b), top: B:10:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c A[Catch: all -> 0x0058, TryCatch #0 {all -> 0x0058, blocks: (B:11:0x0020, B:13:0x0025, B:16:0x002a, B:21:0x0044, B:23:0x004c, B:24:0x005e, B:26:0x0066, B:27:0x006b, B:29:0x008c, B:30:0x00a2, B:39:0x00b4, B:42:0x00ca, B:44:0x00ba, B:45:0x009f, B:46:0x0050, B:47:0x005b), top: B:10:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4 A[Catch: all -> 0x0058, TryCatch #0 {all -> 0x0058, blocks: (B:11:0x0020, B:13:0x0025, B:16:0x002a, B:21:0x0044, B:23:0x004c, B:24:0x005e, B:26:0x0066, B:27:0x006b, B:29:0x008c, B:30:0x00a2, B:39:0x00b4, B:42:0x00ca, B:44:0x00ba, B:45:0x009f, B:46:0x0050, B:47:0x005b), top: B:10:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009f A[Catch: all -> 0x0058, TryCatch #0 {all -> 0x0058, blocks: (B:11:0x0020, B:13:0x0025, B:16:0x002a, B:21:0x0044, B:23:0x004c, B:24:0x005e, B:26:0x0066, B:27:0x006b, B:29:0x008c, B:30:0x00a2, B:39:0x00b4, B:42:0x00ca, B:44:0x00ba, B:45:0x009f, B:46:0x0050, B:47:0x005b), top: B:10:0x0020 }] */
    @Override // p277g0.C7350c
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC7366s mo12693v() {
        int i8;
        int[] iArr;
        C7350c c7350c = this.f30157o;
        if (c7350c.f30156m || c7350c.f30165c) {
            return new C7355h();
        }
        C10812C c10812c = this.f30151h;
        int i9 = this.f30164b;
        HashMap m12713c = c10812c != null ? AbstractC7361n.m12713c(c7350c, this, c7350c.mo12680e()) : null;
        synchronized (AbstractC7361n.f30185b) {
            try {
                AbstractC7361n.m12714d(this);
                if (c10812c != null && c10812c.f46017d != 0) {
                    AbstractC7366s m12701y = m12701y(this.f30157o.mo12679d(), m12713c, this.f30157o.mo12680e());
                    if (!m12701y.equals(C7356i.f30167b)) {
                        return m12701y;
                    }
                    C10812C mo12694w = this.f30157o.mo12694w();
                    if (mo12694w != null) {
                        mo12694w.m17359i(c10812c);
                    } else {
                        this.f30157o.mo12675B(c10812c);
                        this.f30151h = null;
                    }
                    if (this.f30157o.mo12679d() < i9) {
                        this.f30157o.m12700u();
                    }
                    C7350c c7350c2 = this.f30157o;
                    c7350c2.mo12690r(c7350c2.mo12680e().m12707h(i9).m12706a(this.f30153j));
                    this.f30157o.m12702z(i9);
                    C7350c c7350c3 = this.f30157o;
                    i8 = this.f30166d;
                    this.f30166d = -1;
                    if (i8 < 0) {
                        int[] iArr2 = c7350c3.f30154k;
                        AbstractC5444k.m9028h(iArr2, "<this>");
                        int length = iArr2.length;
                        int[] copyOf = Arrays.copyOf(iArr2, length + 1);
                        copyOf[length] = i8;
                        c7350c3.f30154k = copyOf;
                    } else {
                        c7350c3.getClass();
                    }
                    this.f30157o.m12697A(this.f30153j);
                    C7350c c7350c4 = this.f30157o;
                    iArr = this.f30154k;
                    c7350c4.getClass();
                    if (iArr.length == 0) {
                        int[] iArr3 = c7350c4.f30154k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr.length;
                            int[] copyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr, 0, copyOf2, length2, length3);
                            AbstractC5444k.m9025e(copyOf2);
                            iArr = copyOf2;
                        }
                        c7350c4.f30154k = iArr;
                    }
                    this.f30156m = true;
                    if (!this.f30158p) {
                        this.f30158p = true;
                        this.f30157o.mo12686l();
                    }
                    return C7356i.f30167b;
                }
                m12704a();
                if (this.f30157o.mo12679d() < i9) {
                }
                C7350c c7350c22 = this.f30157o;
                c7350c22.mo12690r(c7350c22.mo12680e().m12707h(i9).m12706a(this.f30153j));
                this.f30157o.m12702z(i9);
                C7350c c7350c32 = this.f30157o;
                i8 = this.f30166d;
                this.f30166d = -1;
                if (i8 < 0) {
                }
                this.f30157o.m12697A(this.f30153j);
                C7350c c7350c42 = this.f30157o;
                iArr = this.f30154k;
                c7350c42.getClass();
                if (iArr.length == 0) {
                }
                this.f30156m = true;
                if (!this.f30158p) {
                }
                return C7356i.f30167b;
            } finally {
            }
        }
    }
}
