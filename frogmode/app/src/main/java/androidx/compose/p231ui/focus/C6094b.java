package androidx.compose.p231ui.focus;

import android.view.KeyEvent;
import java.util.ArrayList;
import p008B.C0247o0;
import p009B0.C0287d;
import p026D.C0484G;
import p041E6.C0907f;
import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p062H0.C1351G;
import p062H0.C1373b0;
import p062H0.C1411u0;
import p062H0.InterfaceC1396n;
import p070I0.C1633q;
import p070I0.C1636r;
import p070I0.C1639s;
import p070I0.C1642t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;
import p295i0.AbstractC7737p;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p342n0.AbstractC10245d;
import p342n0.C10243b;
import p342n0.C10246e;
import p342n0.C10247f;
import p342n0.C10249h;
import p342n0.C10250i;
import p342n0.C10252k;
import p342n0.C10253l;
import p342n0.C10257p;
import p342n0.C10263v;
import p342n0.InterfaceC10248g;
import p350o0.C10334d;
import p384s.C10841u;
import p407v.AbstractC11375i;
import p442z0.AbstractC12295c;
import p442z0.InterfaceC12296d;

/* renamed from: androidx.compose.ui.focus.b */
/* loaded from: classes.dex */
public final class C6094b implements InterfaceC10248g {

    /* renamed from: a */
    public final C1639s f24513a;

    /* renamed from: b */
    public final C1636r f24514b;

    /* renamed from: c */
    public final C1633q f24515c;

    /* renamed from: d */
    public final C1633q f24516d;

    /* renamed from: e */
    public final C1642t f24517e;

    /* renamed from: g */
    public final C10246e f24519g;

    /* renamed from: j */
    public C10841u f24522j;

    /* renamed from: f */
    public final C10263v f24518f = new C10263v();

    /* renamed from: h */
    public final C0287d f24520h = new C0287d();

    /* renamed from: i */
    public final InterfaceC7738q f24521i = AbstractC5147m.m8434e(new FocusPropertiesElement(new C10253l(C10249h.f43699o)), new AbstractC1368Y() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return C6094b.this.f24518f.hashCode();
        }

        @Override // p062H0.AbstractC1368Y
        /* renamed from: i */
        public final AbstractC7737p mo2971i() {
            return C6094b.this.f24518f;
        }

        @Override // p062H0.AbstractC1368Y
        /* renamed from: o */
        public final /* bridge */ /* synthetic */ void mo2972o(AbstractC7737p abstractC7737p) {
        }
    });

    public C6094b(C1636r c1636r, C1639s c1639s, C1636r c1636r2, C1633q c1633q, C1633q c1633q2, C1642t c1642t) {
        this.f24513a = c1639s;
        this.f24514b = c1636r2;
        this.f24515c = c1633q;
        this.f24516d = c1633q2;
        this.f24517e = c1642t;
        this.f24519g = new C10246e(c1636r, new C1633q(0, this, C6094b.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0, 8));
    }

    /* renamed from: a */
    public final boolean m10259a(int i8, boolean z8, boolean z9) {
        boolean m16046M;
        int m18602c;
        C0287d c0287d = this.f24520h;
        C10247f c10247f = C10247f.f43697p;
        try {
            if (c0287d.f934a) {
                C0287d.m640a(c0287d);
            }
            c0287d.f934a = true;
            ((C5707d) c0287d.f936c).m9502b(c10247f);
            C10263v c10263v = this.f24518f;
            if (!z8 && ((m18602c = AbstractC11375i.m18602c(AbstractC10102f.m16068p0(c10263v, i8))) == 1 || m18602c == 2 || m18602c == 3)) {
                m16046M = false;
                if (m16046M && z9) {
                    this.f24515c.mo15a();
                }
                return m16046M;
            }
            m16046M = AbstractC10102f.m16046M(c10263v, z8);
            if (m16046M) {
                this.f24515c.mo15a();
            }
            return m16046M;
        } finally {
            C0287d.m641b(c0287d);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:351:0x00b3, code lost:
    
        if (((((~r12) << 6) & r12) & (-9187201950435737472L)) == 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x00b5, code lost:
    
        r2 = r9.m17439b(r10);
        r4 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x00bd, code lost:
    
        if (r9.f46097e != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x00ce, code lost:
    
        if (((r9.f46093a[r2 >> 3] >> ((r2 & 7) << 3)) & 255) != 254) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x00d7, code lost:
    
        r2 = r9.f46095c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x00d9, code lost:
    
        if (r2 <= r14) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x00db, code lost:
    
        r2 = java.lang.Long.compare((r9.f46096d * 32) ^ Long.MIN_VALUE, (r2 * 25) ^ Long.MIN_VALUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x00eb, code lost:
    
        if (r2 > 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x00ed, code lost:
    
        r2 = r9.f46093a;
        r11 = r9.f46095c;
        r12 = r9.f46094b;
        p384s.AbstractC10815F.m17362a(r2, r11);
        r13 = 0;
        r15 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x00f8, code lost:
    
        if (r13 == r11) goto L430;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x00fa, code lost:
    
        r3 = r13 >> 3;
        r20 = (r13 & 7) << 3;
        r16 = (r2[r3] >> r20) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0108, code lost:
    
        if (r16 != r4) goto L431;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x0111, code lost:
    
        if (r16 == 254) goto L432;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0116, code lost:
    
        r16 = p271f3.AbstractC7166j.m12518l(r12[r13]) * (-862048943);
        r21 = r4;
        r4 = (r16 ^ (r16 << 16)) >>> 7;
        r5 = r9.m17439b(r4);
        r4 = r4 & r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x013f, code lost:
    
        if ((((r5 - r4) & r11) / 8) != (((r13 - r4) & r11) / 8)) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x0141, code lost:
    
        r38 = r9;
        r2[r3] = ((r16 & 127) << r20) | (r2[r3] & (~(255 << r20)));
        r2[r2.length - 1] = (r2[0] & 72057594037927935L) | Long.MIN_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x015d, code lost:
    
        r13 = r13 + 1;
        r4 = r21;
        r9 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x0167, code lost:
    
        r38 = r9;
        r4 = r5 >> 3;
        r8 = r2[r4];
        r17 = (r5 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x0178, code lost:
    
        if (((r8 >> r17) & 255) != r21) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x017a, code lost:
    
        r2[r4] = ((~(255 << r17)) & r8) | ((r16 & 127) << r17);
        r2[r3] = (r2[r3] & (~(255 << r20))) | (r21 << r20);
        r12[r5] = r12[r13];
        r12[r13] = 0;
        r15 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x01c8, code lost:
    
        r2[r2.length - 1] = (r2[0] & 72057594037927935L) | Long.MIN_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0381, code lost:
    
        if (r8 == null) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x019f, code lost:
    
        r2[r4] = ((~(255 << r17)) & r8) | ((r16 & 127) << r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x01b2, code lost:
    
        if (r15 != (-1)) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x01b4, code lost:
    
        r15 = p384s.AbstractC10815F.m17363b(r2, r13 + 1, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x01ba, code lost:
    
        r12[r15] = r12[r5];
        r12[r5] = r12[r13];
        r12[r13] = r12[r15];
        r13 = r13 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0113, code lost:
    
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x010a, code lost:
    
        r15 = r13;
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x01d4, code lost:
    
        r21 = r4;
        r4 = r9;
        r4.f46097e = p384s.AbstractC10815F.m17364c(r4.f46095c) - r4.f46096d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x0257, code lost:
    
        r2 = r4.m17439b(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x025b, code lost:
    
        r31 = r2;
        r4.f46096d++;
        r2 = r4.f46097e;
        r3 = r4.f46093a;
        r5 = r31 >> 3;
        r8 = r3[r5];
        r10 = (r31 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0275, code lost:
    
        if (((r8 >> r10) & 255) != r21) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0277, code lost:
    
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x027a, code lost:
    
        r4.f46097e = r2 - r14;
        r2 = r4.f46095c;
        r6 = (r6 << r10) | (r8 & (~(255 << r10)));
        r3[r5] = r6;
        r3[(((r31 - 7) & r2) + (r2 & 7)) >> 3] = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0279, code lost:
    
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x01e6, code lost:
    
        r21 = 128;
        r4 = r9;
        r2 = p384s.AbstractC10815F.m17365d(r4.f46095c);
        r5 = r4.f46093a;
        r8 = r4.f46094b;
        r9 = r4.f46095c;
        r4.m17440c(r2);
        r2 = r4.f46093a;
        r11 = r4.f46094b;
        r12 = r4.f46095c;
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0201, code lost:
    
        if (r13 >= r9) goto L439;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0211, code lost:
    
        if (((r5[r13 >> 3] >> ((r13 & 7) << 3)) & 255) >= 128) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0213, code lost:
    
        r14 = r8[r13];
        r16 = p271f3.AbstractC7166j.m12518l(r14) * (-862048943);
        r3 = r4.m17439b((r16 ^ (r16 << 16)) >>> 7);
        r17 = r2;
        r18 = r3 >> 3;
        r19 = (r3 & 7) << 3;
        r2 = (r17[r18] & (~(255 << r19))) | ((r16 & 127) << r19);
        r17[r18] = r2;
        r17[(((r3 - 7) & r12) + (r12 & 7)) >> 3] = r2;
        r11[r3] = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x0252, code lost:
    
        r13 = r13 + 1;
        r2 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x0250, code lost:
    
        r17 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x00d0, code lost:
    
        r21 = 128;
        r4 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0321, code lost:
    
        if (((r9 & ((~r9) << 6)) & (-9187201950435737472L)) == 0) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0323, code lost:
    
        r5 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x04a0  */
    /* JADX WARN: Type inference failed for: r2v16, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r2v17, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r2v21, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r2v22, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r2v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r2v95 */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r3v84 */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r7v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v74 */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r8v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v68 */
    /* JADX WARN: Type inference failed for: r8v69 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v70 */
    /* JADX WARN: Type inference failed for: r8v71 */
    /* JADX WARN: Type inference failed for: r8v72 */
    /* JADX WARN: Type inference failed for: r8v73 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v52 */
    /* JADX WARN: Type inference failed for: r9v53 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m10260b(KeyEvent keyEvent, InterfaceC5040a interfaceC5040a) {
        boolean z8;
        int i8;
        AbstractC1398o abstractC1398o;
        AbstractC7737p abstractC7737p;
        C1373b0 c1373b0;
        AbstractC1398o abstractC1398o2;
        C1373b0 c1373b02;
        int size;
        C1373b0 c1373b03;
        long j8;
        C10841u c10841u;
        int i9;
        if (this.f24519g.m16363a()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
            return false;
        }
        long m19544u = AbstractC12295c.m19544u(keyEvent);
        int m19546w = AbstractC12295c.m19546w(keyEvent);
        int i10 = 8;
        if (m19546w == 2) {
            C10841u c10841u2 = this.f24522j;
            if (c10841u2 == null) {
                c10841u2 = new C10841u(3);
                this.f24522j = c10841u2;
            }
            C10841u c10841u3 = c10841u2;
            int i11 = ((int) (m19544u ^ (m19544u >>> 32))) * (-862048943);
            int i12 = i11 ^ (i11 << 16);
            int i13 = i12 >>> 7;
            int i14 = i12 & 127;
            int i15 = c10841u3.f46095c;
            int i16 = i13 & i15;
            int i17 = 0;
            z8 = false;
            loop0: while (true) {
                long[] jArr = c10841u3.f46093a;
                int i18 = i16 >> 3;
                int i19 = (i16 & 7) << 3;
                long j9 = (jArr[i18] >>> i19) | ((jArr[i18 + 1] << (64 - i19)) & ((-i19) >> 63));
                long j10 = i14;
                j8 = m19544u;
                long j11 = j9 ^ (j10 * 72340172838076673L);
                long j12 = (j11 - 72340172838076673L) & (~j11) & (-9187201950435737472L);
                while (true) {
                    if (j12 == 0) {
                        break;
                    }
                    i9 = (i16 + (Long.numberOfTrailingZeros(j12) >> 3)) & i15;
                    if (c10841u3.f46094b[i9] == j8) {
                        c10841u = c10841u3;
                        break loop0;
                    }
                    j12 &= j12 - 1;
                }
                i17 += 8;
                i16 = (i16 + i17) & i15;
                m19544u = j8;
                i10 = 8;
            }
            c10841u.f46094b[i9] = j8;
        } else {
            z8 = false;
            if (m19546w == 1) {
                C10841u c10841u4 = this.f24522j;
                if (c10841u4 != null && c10841u4.m17438a(m19544u)) {
                    C10841u c10841u5 = this.f24522j;
                    if (c10841u5 != null) {
                        int i20 = ((int) ((m19544u >>> 32) ^ m19544u)) * (-862048943);
                        int i21 = (i20 << 16) ^ i20;
                        int i22 = i21 & 127;
                        int i23 = c10841u5.f46095c;
                        int i24 = (i21 >>> 7) & i23;
                        int i25 = 0;
                        loop23: while (true) {
                            long[] jArr2 = c10841u5.f46093a;
                            int i26 = i24 >> 3;
                            int i27 = (i24 & 7) << 3;
                            long j13 = ((jArr2[i26 + 1] << (64 - i27)) & ((-i27) >> 63)) | (jArr2[i26] >>> i27);
                            long j14 = (i22 * 72340172838076673L) ^ j13;
                            long j15 = (~j14) & (j14 - 72340172838076673L) & (-9187201950435737472L);
                            while (true) {
                                if (j15 == 0) {
                                    break;
                                }
                                int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j15) >> 3) + i24) & i23;
                                if (c10841u5.f46094b[numberOfTrailingZeros] == m19544u) {
                                    i8 = numberOfTrailingZeros;
                                    break loop23;
                                }
                                j15 &= j15 - 1;
                            }
                            i25 += 8;
                            i24 = (i24 + i25) & i23;
                        }
                        if (i8 >= 0) {
                            c10841u5.f46096d--;
                            long[] jArr3 = c10841u5.f46093a;
                            int i28 = c10841u5.f46095c;
                            int i29 = i8 >> 3;
                            int i30 = (i8 & 7) << 3;
                            long j16 = (jArr3[i29] & (~(255 << i30))) | (254 << i30);
                            jArr3[i29] = j16;
                            jArr3[(((i8 - 7) & i28) + (i28 & 7)) >> 3] = j16;
                        }
                    }
                }
                return z8;
            }
        }
        C10263v c10263v = this.f24518f;
        C10263v m16123b0 = AbstractC10108l.m16123b0(c10263v);
        if (m16123b0 != null) {
            AbstractC7737p abstractC7737p2 = m16123b0.f31625m;
            if (!abstractC7737p2.f31637y) {
                AbstractC5779a.m9577U("visitLocalDescendants called on an unattached node");
                throw null;
            }
            if ((abstractC7737p2.f31628p & 9216) != 0) {
                abstractC7737p = null;
                for (AbstractC7737p abstractC7737p3 = abstractC7737p2.f31630r; abstractC7737p3 != null; abstractC7737p3 = abstractC7737p3.f31630r) {
                    int i31 = abstractC7737p3.f31627o;
                    if ((i31 & 9216) != 0) {
                        if ((i31 & 1024) != 0) {
                            break;
                        }
                        abstractC7737p = abstractC7737p3;
                    }
                }
            } else {
                abstractC7737p = null;
            }
        }
        if (m16123b0 != null) {
            AbstractC7737p abstractC7737p4 = m16123b0.f31625m;
            if (!abstractC7737p4.f31637y) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            C1351G m3016q = AbstractC1382g.m3016q(m16123b0);
            loop13: while (true) {
                if (m3016q == null) {
                    abstractC1398o2 = 0;
                    break;
                }
                if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 8192) != 0) {
                    while (abstractC7737p4 != null) {
                        if ((abstractC7737p4.f31627o & 8192) != 0) {
                            ?? r9 = 0;
                            abstractC1398o2 = abstractC7737p4;
                            while (abstractC1398o2 != 0) {
                                if (abstractC1398o2 instanceof InterfaceC12296d) {
                                    break loop13;
                                }
                                if ((abstractC1398o2.f31627o & 8192) != 0 && (abstractC1398o2 instanceof AbstractC1398o)) {
                                    AbstractC7737p abstractC7737p5 = abstractC1398o2.f4900A;
                                    int i32 = 0;
                                    abstractC1398o2 = abstractC1398o2;
                                    r9 = r9;
                                    while (abstractC7737p5 != null) {
                                        if ((abstractC7737p5.f31627o & 8192) != 0) {
                                            i32++;
                                            r9 = r9;
                                            if (i32 == 1) {
                                                abstractC1398o2 = abstractC7737p5;
                                            } else {
                                                if (r9 == 0) {
                                                    r9 = new C5707d(new AbstractC7737p[16]);
                                                }
                                                if (abstractC1398o2 != 0) {
                                                    r9.m9502b(abstractC1398o2);
                                                    abstractC1398o2 = 0;
                                                }
                                                r9.m9502b(abstractC7737p5);
                                            }
                                        }
                                        abstractC7737p5 = abstractC7737p5.f31630r;
                                        abstractC1398o2 = abstractC1398o2;
                                        r9 = r9;
                                    }
                                    if (i32 == 1) {
                                    }
                                }
                                abstractC1398o2 = AbstractC1382g.m3003d(r9);
                            }
                        }
                        abstractC7737p4 = abstractC7737p4.f31629q;
                    }
                }
                m3016q = m3016q.m2879s();
                abstractC7737p4 = (m3016q == null || (c1373b02 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b02.f4810e;
            }
            InterfaceC1396n interfaceC1396n = (InterfaceC12296d) abstractC1398o2;
            if (interfaceC1396n != null) {
                abstractC7737p = ((AbstractC7737p) interfaceC1396n).f31625m;
                if (abstractC7737p != null) {
                    AbstractC7737p abstractC7737p6 = abstractC7737p.f31625m;
                    if (!abstractC7737p6.f31637y) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    AbstractC7737p abstractC7737p7 = abstractC7737p6.f31629q;
                    C1351G m3016q2 = AbstractC1382g.m3016q(abstractC7737p);
                    ArrayList arrayList = null;
                    while (m3016q2 != null) {
                        if ((((AbstractC7737p) m3016q2.f4651J.f4811f).f31628p & 8192) != 0) {
                            while (abstractC7737p7 != null) {
                                if ((abstractC7737p7.f31627o & 8192) != 0) {
                                    AbstractC7737p abstractC7737p8 = abstractC7737p7;
                                    C5707d c5707d = null;
                                    while (abstractC7737p8 != null) {
                                        if (abstractC7737p8 instanceof InterfaceC12296d) {
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                            }
                                            arrayList.add(abstractC7737p8);
                                        } else if ((abstractC7737p8.f31627o & 8192) != 0 && (abstractC7737p8 instanceof AbstractC1398o)) {
                                            int i33 = 0;
                                            for (AbstractC7737p abstractC7737p9 = ((AbstractC1398o) abstractC7737p8).f4900A; abstractC7737p9 != null; abstractC7737p9 = abstractC7737p9.f31630r) {
                                                if ((abstractC7737p9.f31627o & 8192) != 0) {
                                                    i33++;
                                                    if (i33 == 1) {
                                                        abstractC7737p8 = abstractC7737p9;
                                                    } else {
                                                        if (c5707d == null) {
                                                            c5707d = new C5707d(new AbstractC7737p[16]);
                                                        }
                                                        if (abstractC7737p8 != null) {
                                                            c5707d.m9502b(abstractC7737p8);
                                                            abstractC7737p8 = null;
                                                        }
                                                        c5707d.m9502b(abstractC7737p9);
                                                    }
                                                }
                                            }
                                            if (i33 == 1) {
                                            }
                                        }
                                        abstractC7737p8 = AbstractC1382g.m3003d(c5707d);
                                    }
                                }
                                abstractC7737p7 = abstractC7737p7.f31629q;
                            }
                        }
                        m3016q2 = m3016q2.m2879s();
                        abstractC7737p7 = (m3016q2 == null || (c1373b03 = m3016q2.f4651J) == null) ? null : (C1411u0) c1373b03.f4810e;
                    }
                    if (arrayList != null && arrayList.size() - 1 >= 0) {
                        while (true) {
                            int i34 = size - 1;
                            if (((InterfaceC12296d) arrayList.get(size)).mo18896n(keyEvent)) {
                                return true;
                            }
                            if (i34 < 0) {
                                break;
                            }
                            size = i34;
                        }
                    }
                    AbstractC1398o abstractC1398o3 = abstractC7737p.f31625m;
                    ?? r3 = 0;
                    while (abstractC1398o3 != 0) {
                        if (abstractC1398o3 instanceof InterfaceC12296d) {
                            if (((InterfaceC12296d) abstractC1398o3).mo18896n(keyEvent)) {
                                return true;
                            }
                        } else if ((abstractC1398o3.f31627o & 8192) != 0 && (abstractC1398o3 instanceof AbstractC1398o)) {
                            AbstractC7737p abstractC7737p10 = abstractC1398o3.f4900A;
                            int i35 = 0;
                            abstractC1398o3 = abstractC1398o3;
                            r3 = r3;
                            while (abstractC7737p10 != null) {
                                if ((abstractC7737p10.f31627o & 8192) != 0) {
                                    i35++;
                                    r3 = r3;
                                    if (i35 == 1) {
                                        abstractC1398o3 = abstractC7737p10;
                                    } else {
                                        if (r3 == 0) {
                                            r3 = new C5707d(new AbstractC7737p[16]);
                                        }
                                        if (abstractC1398o3 != 0) {
                                            r3.m9502b(abstractC1398o3);
                                            abstractC1398o3 = 0;
                                        }
                                        r3.m9502b(abstractC7737p10);
                                    }
                                }
                                abstractC7737p10 = abstractC7737p10.f31630r;
                                abstractC1398o3 = abstractC1398o3;
                                r3 = r3;
                            }
                            if (i35 == 1) {
                            }
                        }
                        abstractC1398o3 = AbstractC1382g.m3003d(r3);
                    }
                    if (((Boolean) interfaceC5040a.mo15a()).booleanValue()) {
                        return true;
                    }
                    AbstractC1398o abstractC1398o4 = abstractC7737p.f31625m;
                    ?? r32 = 0;
                    while (abstractC1398o4 != 0) {
                        if (abstractC1398o4 instanceof InterfaceC12296d) {
                            if (((InterfaceC12296d) abstractC1398o4).mo18895O(keyEvent)) {
                                return true;
                            }
                        } else if ((abstractC1398o4.f31627o & 8192) != 0 && (abstractC1398o4 instanceof AbstractC1398o)) {
                            AbstractC7737p abstractC7737p11 = abstractC1398o4.f4900A;
                            int i36 = 0;
                            abstractC1398o4 = abstractC1398o4;
                            r32 = r32;
                            while (abstractC7737p11 != null) {
                                if ((abstractC7737p11.f31627o & 8192) != 0) {
                                    i36++;
                                    r32 = r32;
                                    if (i36 == 1) {
                                        abstractC1398o4 = abstractC7737p11;
                                    } else {
                                        if (r32 == 0) {
                                            r32 = new C5707d(new AbstractC7737p[16]);
                                        }
                                        if (abstractC1398o4 != 0) {
                                            r32.m9502b(abstractC1398o4);
                                            abstractC1398o4 = 0;
                                        }
                                        r32.m9502b(abstractC7737p11);
                                    }
                                }
                                abstractC7737p11 = abstractC7737p11.f31630r;
                                abstractC1398o4 = abstractC1398o4;
                                r32 = r32;
                            }
                            if (i36 == 1) {
                            }
                        }
                        abstractC1398o4 = AbstractC1382g.m3003d(r32);
                    }
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        for (int i37 = 0; i37 < size2; i37++) {
                            if (((InterfaceC12296d) arrayList.get(i37)).mo18895O(keyEvent)) {
                                return true;
                            }
                        }
                    }
                }
                return z8;
            }
        }
        AbstractC7737p abstractC7737p12 = c10263v.f31625m;
        if (!abstractC7737p12.f31637y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC7737p abstractC7737p13 = abstractC7737p12.f31629q;
        C1351G m3016q3 = AbstractC1382g.m3016q(c10263v);
        loop17: while (true) {
            if (m3016q3 == null) {
                abstractC1398o = 0;
                break;
            }
            if ((((AbstractC7737p) m3016q3.f4651J.f4811f).f31628p & 8192) != 0) {
                while (abstractC7737p13 != null) {
                    if ((abstractC7737p13.f31627o & 8192) != 0) {
                        abstractC1398o = abstractC7737p13;
                        ?? r8 = 0;
                        while (abstractC1398o != 0) {
                            if (abstractC1398o instanceof InterfaceC12296d) {
                                break loop17;
                            }
                            if ((abstractC1398o.f31627o & 8192) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                AbstractC7737p abstractC7737p14 = abstractC1398o.f4900A;
                                int i38 = 0;
                                abstractC1398o = abstractC1398o;
                                r8 = r8;
                                while (abstractC7737p14 != null) {
                                    if ((abstractC7737p14.f31627o & 8192) != 0) {
                                        i38++;
                                        r8 = r8;
                                        if (i38 == 1) {
                                            abstractC1398o = abstractC7737p14;
                                        } else {
                                            if (r8 == 0) {
                                                r8 = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC1398o != 0) {
                                                r8.m9502b(abstractC1398o);
                                                abstractC1398o = 0;
                                            }
                                            r8.m9502b(abstractC7737p14);
                                        }
                                    }
                                    abstractC7737p14 = abstractC7737p14.f31630r;
                                    abstractC1398o = abstractC1398o;
                                    r8 = r8;
                                }
                                if (i38 == 1) {
                                }
                            }
                            abstractC1398o = AbstractC1382g.m3003d(r8);
                        }
                    }
                    abstractC7737p13 = abstractC7737p13.f31629q;
                }
            }
            m3016q3 = m3016q3.m2879s();
            abstractC7737p13 = (m3016q3 == null || (c1373b0 = m3016q3.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
        }
        InterfaceC1396n interfaceC1396n2 = (InterfaceC12296d) abstractC1398o;
        abstractC7737p = interfaceC1396n2 != null ? ((AbstractC7737p) interfaceC1396n2).f31625m : null;
        if (abstractC7737p != null) {
        }
        return z8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [H0.u0] */
    /* JADX WARN: Type inference failed for: r3v5, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r5v13, types: [n0.v] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [Y.d] */
    /* renamed from: c */
    public final Boolean m10261c(int i8, C10334d c10334d, InterfaceC5042c interfaceC5042c) {
        Boolean bool;
        Boolean bool2;
        C1373b0 c1373b0;
        C10257p c10257p;
        C10257p c10257p2;
        C10263v c10263v = this.f24518f;
        C10263v m16123b0 = AbstractC10108l.m16123b0(c10263v);
        C1642t c1642t = this.f24517e;
        int i9 = 4;
        if (m16123b0 != null) {
            EnumC6458m enumC6458m = (EnumC6458m) c1642t.get();
            bool = null;
            C10252k m16373y0 = m16123b0.m16373y0();
            if (i8 == 1) {
                c10257p = m16373y0.f43705b;
            } else if (i8 == 2) {
                c10257p = m16373y0.f43706c;
            } else if (i8 == 5) {
                c10257p = m16373y0.f43707d;
            } else if (i8 == 6) {
                c10257p = m16373y0.f43708e;
            } else if (i8 == 3) {
                int ordinal = enumC6458m.ordinal();
                if (ordinal == 0) {
                    c10257p2 = m16373y0.f43711h;
                } else {
                    if (ordinal != 1) {
                        throw new C0907f();
                    }
                    c10257p2 = m16373y0.f43712i;
                }
                if (c10257p2 == C10257p.f43720b) {
                    c10257p2 = null;
                }
                if (c10257p2 == null) {
                    c10257p = m16373y0.f43709f;
                }
                c10257p = c10257p2;
            } else if (i8 == 4) {
                int ordinal2 = enumC6458m.ordinal();
                if (ordinal2 == 0) {
                    c10257p2 = m16373y0.f43712i;
                } else {
                    if (ordinal2 != 1) {
                        throw new C0907f();
                    }
                    c10257p2 = m16373y0.f43711h;
                }
                if (c10257p2 == C10257p.f43720b) {
                    c10257p2 = null;
                }
                if (c10257p2 == null) {
                    c10257p = m16373y0.f43710g;
                }
                c10257p = c10257p2;
            } else if (i8 == 7) {
                c10257p = (C10257p) m16373y0.f43713j.mo350c(new C10243b(i8));
            } else {
                if (i8 != 8) {
                    throw new IllegalStateException("invalid FocusDirection");
                }
                c10257p = (C10257p) m16373y0.f43714k.mo350c(new C10243b(i8));
            }
            if (!AbstractC5444k.m9023c(c10257p, C10257p.f43721c)) {
                if (!AbstractC5444k.m9023c(c10257p, C10257p.f43720b)) {
                    return Boolean.valueOf(c10257p.m16365a(interfaceC5042c));
                }
            }
            return bool;
        }
        bool = null;
        m16123b0 = null;
        EnumC6458m enumC6458m2 = (EnumC6458m) c1642t.get();
        C0247o0 c0247o0 = new C0247o0(m16123b0, this, interfaceC5042c);
        if (i8 == 1 || i8 == 2) {
            return Boolean.valueOf(AbstractC10245d.m16358d(c10263v, i8, c0247o0));
        }
        if (i8 == 3 || i8 == 4 || i8 == 5 || i8 == 6) {
            return AbstractC8970b.m15014S(i8, c0247o0, c10263v, c10334d);
        }
        if (i8 == 7) {
            int ordinal3 = enumC6458m2.ordinal();
            if (ordinal3 != 0) {
                if (ordinal3 != 1) {
                    throw new C0907f();
                }
                i9 = 3;
            }
            C10263v m16123b02 = AbstractC10108l.m16123b0(c10263v);
            if (m16123b02 != null) {
                return AbstractC8970b.m15014S(i9, c0247o0, m16123b02, c10334d);
            }
            return bool;
        }
        if (i8 != 8) {
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) C10243b.m16354a(i8))).toString());
        }
        C10263v m16123b03 = AbstractC10108l.m16123b0(c10263v);
        boolean z8 = false;
        if (m16123b03 != null) {
            AbstractC7737p abstractC7737p = m16123b03.f31625m;
            if (!abstractC7737p.f31637y) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            ?? r3 = abstractC7737p.f31629q;
            C1351G m3016q = AbstractC1382g.m3016q(m16123b03);
            loop0: while (m3016q != null) {
                if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 1024) != 0) {
                    for (AbstractC7737p abstractC7737p2 = r3; abstractC7737p2 != null; abstractC7737p2 = abstractC7737p2.f31629q) {
                        if ((abstractC7737p2.f31627o & 1024) != 0) {
                            AbstractC1398o abstractC1398o = abstractC7737p2;
                            ?? r62 = bool;
                            while (abstractC1398o != 0) {
                                if (abstractC1398o instanceof C10263v) {
                                    ?? r52 = (C10263v) abstractC1398o;
                                    if (r52.m16373y0().f43704a) {
                                        bool2 = r52;
                                        break loop0;
                                    }
                                } else if ((abstractC1398o.f31627o & 1024) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                    AbstractC7737p abstractC7737p3 = abstractC1398o.f4900A;
                                    int i10 = 0;
                                    abstractC1398o = abstractC1398o;
                                    r62 = r62;
                                    while (abstractC7737p3 != null) {
                                        if ((abstractC7737p3.f31627o & 1024) != 0) {
                                            i10++;
                                            r62 = r62;
                                            if (i10 == 1) {
                                                abstractC1398o = abstractC7737p3;
                                            } else {
                                                if (r62 == 0) {
                                                    r62 = new C5707d(new AbstractC7737p[16]);
                                                }
                                                if (abstractC1398o != 0) {
                                                    r62.m9502b(abstractC1398o);
                                                    abstractC1398o = bool;
                                                }
                                                r62.m9502b(abstractC7737p3);
                                            }
                                        }
                                        abstractC7737p3 = abstractC7737p3.f31630r;
                                        abstractC1398o = abstractC1398o;
                                        r62 = r62;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                abstractC1398o = AbstractC1382g.m3003d(r62);
                            }
                        }
                    }
                }
                m3016q = m3016q.m2879s();
                r3 = (m3016q == null || (c1373b0 = m3016q.f4651J) == null) ? bool : (C1411u0) c1373b0.f4810e;
            }
        }
        bool2 = bool;
        if (bool2 != null && !bool2.equals(c10263v)) {
            z8 = ((Boolean) c0247o0.mo350c(bool2)).booleanValue();
        }
        return Boolean.valueOf(z8);
    }

    /* renamed from: d */
    public final boolean m10262d(int i8) {
        C5457x c5457x = new C5457x();
        c5457x.f22113m = Boolean.FALSE;
        Boolean m10261c = m10261c(i8, (C10334d) this.f24516d.mo15a(), new C0484G(c5457x, i8, 2));
        if (m10261c != null && c5457x.f22113m != null) {
            Boolean bool = Boolean.TRUE;
            if (!m10261c.equals(bool) || !AbstractC5444k.m9023c(c5457x.f22113m, bool)) {
                if (i8 != 1 && i8 != 2) {
                    return ((Boolean) this.f24514b.mo350c(new C10243b(i8))).booleanValue();
                }
                if (m10259a(i8, false, false)) {
                    Boolean m10261c2 = m10261c(i8, null, new C10250i(i8));
                    if (m10261c2 != null ? m10261c2.booleanValue() : false) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
