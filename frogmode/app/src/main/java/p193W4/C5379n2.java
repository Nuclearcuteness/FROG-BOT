package p193W4;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.List;
import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: W4.n2 */
/* loaded from: classes3.dex */
public final class C5379n2 {

    /* renamed from: a */
    public final int f21844a;

    /* renamed from: b */
    public final String f21845b;

    /* renamed from: c */
    public final String f21846c;

    /* renamed from: d */
    public final String f21847d;

    /* renamed from: e */
    public final String f21848e;

    /* renamed from: f */
    public final String f21849f;

    /* renamed from: g */
    public final List f21850g;

    /* renamed from: h */
    public final int f21851h;

    /* renamed from: i */
    public final int f21852i;

    /* renamed from: j */
    public final List f21853j;

    /* renamed from: k */
    public final long f21854k;

    /* renamed from: l */
    public final String f21855l;

    /* renamed from: m */
    public final int f21856m;

    /* renamed from: n */
    public final String f21857n;

    public C5379n2(int i8, String str, String str2, String str3, String str4, String str5, List list, int i9, int i10, List list2, long j8, String str6, int i11, String str7) {
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(str2, "romaji");
        AbstractC5444k.m9028h(str3, "cover");
        AbstractC5444k.m9028h(str4, "banner");
        AbstractC5444k.m9028h(str5, "description");
        AbstractC5444k.m9028h(list, "genres");
        AbstractC5444k.m9028h(list2, "links");
        AbstractC5444k.m9028h(str6, "posterCover");
        AbstractC5444k.m9028h(str7, "status");
        this.f21844a = i8;
        this.f21845b = str;
        this.f21846c = str2;
        this.f21847d = str3;
        this.f21848e = str4;
        this.f21849f = str5;
        this.f21850g = list;
        this.f21851h = i9;
        this.f21852i = i10;
        this.f21853j = list2;
        this.f21854k = j8;
        this.f21855l = str6;
        this.f21856m = i11;
        this.f21857n = str7;
    }

    /* renamed from: a */
    public static C5379n2 m8868a(C5379n2 c5379n2, int i8, String str, String str2, String str3, String str4, String str5, List list, int i9, int i10, ArrayList arrayList, long j8, String str6, int i11, int i12) {
        int i13 = (i12 & 1) != 0 ? c5379n2.f21844a : i8;
        String str7 = (i12 & 2) != 0 ? c5379n2.f21845b : str;
        String str8 = (i12 & 4) != 0 ? c5379n2.f21846c : str2;
        String str9 = (i12 & 8) != 0 ? c5379n2.f21847d : str3;
        String str10 = (i12 & 16) != 0 ? c5379n2.f21848e : str4;
        String str11 = (i12 & 32) != 0 ? c5379n2.f21849f : str5;
        List list2 = (i12 & 64) != 0 ? c5379n2.f21850g : list;
        int i14 = (i12 & 128) != 0 ? c5379n2.f21851h : i9;
        int i15 = (i12 & 256) != 0 ? c5379n2.f21852i : i10;
        List list3 = (i12 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? c5379n2.f21853j : arrayList;
        long j9 = (i12 & 1024) != 0 ? c5379n2.f21854k : j8;
        String str12 = (i12 & 2048) != 0 ? c5379n2.f21855l : str6;
        int i16 = (i12 & 4096) != 0 ? c5379n2.f21856m : i11;
        String str13 = c5379n2.f21857n;
        c5379n2.getClass();
        AbstractC5444k.m9028h(str7, "name");
        AbstractC5444k.m9028h(str8, "romaji");
        AbstractC5444k.m9028h(str9, "cover");
        AbstractC5444k.m9028h(str10, "banner");
        AbstractC5444k.m9028h(str11, "description");
        AbstractC5444k.m9028h(list2, "genres");
        AbstractC5444k.m9028h(list3, "links");
        AbstractC5444k.m9028h(str12, "posterCover");
        AbstractC5444k.m9028h(str13, "status");
        return new C5379n2(i13, str7, str8, str9, str10, str11, list2, i14, i15, list3, j9, str12, i16, str13);
    }

    /* renamed from: b */
    public final List m8869b() {
        return this.f21850g;
    }

    /* renamed from: c */
    public final int m8870c() {
        return this.f21844a;
    }

    /* renamed from: d */
    public final int m8871d() {
        return this.f21851h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5379n2)) {
            return false;
        }
        C5379n2 c5379n2 = (C5379n2) obj;
        return this.f21844a == c5379n2.f21844a && AbstractC5444k.m9023c(this.f21845b, c5379n2.f21845b) && AbstractC5444k.m9023c(this.f21846c, c5379n2.f21846c) && AbstractC5444k.m9023c(this.f21847d, c5379n2.f21847d) && AbstractC5444k.m9023c(this.f21848e, c5379n2.f21848e) && AbstractC5444k.m9023c(this.f21849f, c5379n2.f21849f) && AbstractC5444k.m9023c(this.f21850g, c5379n2.f21850g) && this.f21851h == c5379n2.f21851h && this.f21852i == c5379n2.f21852i && AbstractC5444k.m9023c(this.f21853j, c5379n2.f21853j) && this.f21854k == c5379n2.f21854k && AbstractC5444k.m9023c(this.f21855l, c5379n2.f21855l) && this.f21856m == c5379n2.f21856m && AbstractC5444k.m9023c(this.f21857n, c5379n2.f21857n);
    }

    public final int hashCode() {
        int m16462p = AbstractC10303E.m16462p((((AbstractC10303E.m16462p(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f21844a * 31, 31, this.f21845b), 31, this.f21846c), 31, this.f21847d), 31, this.f21848e), 31, this.f21849f), 31, this.f21850g) + this.f21851h) * 31) + this.f21852i) * 31, 31, this.f21853j);
        long j8 = this.f21854k;
        return this.f21857n.hashCode() + ((AbstractC0203L.m503d((m16462p + ((int) (j8 ^ (j8 >>> 32)))) * 31, 31, this.f21855l) + this.f21856m) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MangaTitle(id=");
        sb.append(this.f21844a);
        sb.append(", name=");
        sb.append(this.f21845b);
        sb.append(", romaji=");
        sb.append(this.f21846c);
        sb.append(", cover=");
        sb.append(this.f21847d);
        sb.append(", banner=");
        sb.append(this.f21848e);
        sb.append(", description=");
        sb.append(this.f21849f);
        sb.append(", genres=");
        sb.append(this.f21850g);
        sb.append(", score=");
        sb.append(this.f21851h);
        sb.append(", chapters=");
        sb.append(this.f21852i);
        sb.append(", links=");
        sb.append(this.f21853j);
        sb.append(", updatedAt=");
        sb.append(this.f21854k);
        sb.append(", posterCover=");
        sb.append(this.f21855l);
        sb.append(", startYear=");
        sb.append(this.f21856m);
        sb.append(", status=");
        return AbstractC5147m.m8448s(sb, this.f21857n, ")");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ C5379n2(int r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.util.List r25, int r26, int r27, java.util.List r28, long r29, java.lang.String r31, int r32, java.lang.String r33, int r34) {
        /*
            r18 = this;
            r0 = r34
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto La
            F6.z r1 = p050F6.C1157z.f3959m
            r12 = r1
            goto Lc
        La:
            r12 = r28
        Lc:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L14
            r1 = 0
            r13 = r1
            goto L16
        L14:
            r13 = r29
        L16:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            java.lang.String r2 = ""
            if (r1 == 0) goto L1e
            r15 = r2
            goto L20
        L1e:
            r15 = r31
        L20:
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L3d
            r17 = r2
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r11 = r27
            r16 = r32
            r2 = r18
            goto L55
        L3d:
            r17 = r33
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r11 = r27
            r16 = r32
        L55:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p193W4.C5379n2.<init>(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, int, int, java.util.List, long, java.lang.String, int, java.lang.String, int):void");
    }
}
