package p320k5;

import java.util.List;
import java.util.Set;
import p008B.AbstractC0203L;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: k5.Q3 */
/* loaded from: classes3.dex */
public final class C9142Q3 {

    /* renamed from: a */
    public final int f38407a;

    /* renamed from: b */
    public final String f38408b;

    /* renamed from: c */
    public final String f38409c;

    /* renamed from: d */
    public final String f38410d;

    /* renamed from: e */
    public final String f38411e;

    /* renamed from: f */
    public final String f38412f;

    /* renamed from: g */
    public final String f38413g;

    /* renamed from: h */
    public final List f38414h;

    /* renamed from: i */
    public final String f38415i;

    /* renamed from: j */
    public final Set f38416j;

    /* renamed from: k */
    public final String f38417k;

    /* renamed from: l */
    public final Set f38418l;

    public C9142Q3(int i8, String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, Set set, String str8, Set set2) {
        AbstractC5444k.m9028h(str, "key");
        AbstractC5444k.m9028h(str2, "name");
        AbstractC5444k.m9028h(str7, "searchText");
        AbstractC5444k.m9028h(set, "daddyIds");
        AbstractC5444k.m9028h(str8, "availabilityMessage");
        AbstractC5444k.m9028h(set2, "famelackIds");
        this.f38407a = i8;
        this.f38408b = str;
        this.f38409c = str2;
        this.f38410d = str3;
        this.f38411e = str4;
        this.f38412f = str5;
        this.f38413g = str6;
        this.f38414h = list;
        this.f38415i = str7;
        this.f38416j = set;
        this.f38417k = str8;
        this.f38418l = set2;
    }

    /* renamed from: a */
    public static C9142Q3 m15275a(C9142Q3 c9142q3, String str) {
        C1157z c1157z = C1157z.f3959m;
        int i8 = c9142q3.f38407a;
        String str2 = c9142q3.f38408b;
        String str3 = c9142q3.f38409c;
        String str4 = c9142q3.f38410d;
        String str5 = c9142q3.f38411e;
        String str6 = c9142q3.f38412f;
        String str7 = c9142q3.f38413g;
        String str8 = c9142q3.f38415i;
        Set set = c9142q3.f38416j;
        Set set2 = c9142q3.f38418l;
        c9142q3.getClass();
        AbstractC5444k.m9028h(str2, "key");
        AbstractC5444k.m9028h(str3, "name");
        AbstractC5444k.m9028h(str4, "logo");
        AbstractC5444k.m9028h(str5, "category");
        AbstractC5444k.m9028h(str6, "country");
        AbstractC5444k.m9028h(str7, "guideId");
        AbstractC5444k.m9028h(str8, "searchText");
        AbstractC5444k.m9028h(set, "daddyIds");
        AbstractC5444k.m9028h(set2, "famelackIds");
        return new C9142Q3(i8, str2, str3, str4, str5, str6, str7, c1157z, str8, set, str, set2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9142Q3)) {
            return false;
        }
        C9142Q3 c9142q3 = (C9142Q3) obj;
        return this.f38407a == c9142q3.f38407a && AbstractC5444k.m9023c(this.f38408b, c9142q3.f38408b) && AbstractC5444k.m9023c(this.f38409c, c9142q3.f38409c) && AbstractC5444k.m9023c(this.f38410d, c9142q3.f38410d) && AbstractC5444k.m9023c(this.f38411e, c9142q3.f38411e) && AbstractC5444k.m9023c(this.f38412f, c9142q3.f38412f) && AbstractC5444k.m9023c(this.f38413g, c9142q3.f38413g) && AbstractC5444k.m9023c(this.f38414h, c9142q3.f38414h) && AbstractC5444k.m9023c(this.f38415i, c9142q3.f38415i) && AbstractC5444k.m9023c(this.f38416j, c9142q3.f38416j) && AbstractC5444k.m9023c(this.f38417k, c9142q3.f38417k) && AbstractC5444k.m9023c(this.f38418l, c9142q3.f38418l);
    }

    public final int hashCode() {
        return this.f38418l.hashCode() + AbstractC0203L.m503d((this.f38416j.hashCode() + AbstractC0203L.m503d(AbstractC10303E.m16462p(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f38407a * 31, 31, this.f38408b), 31, this.f38409c), 31, this.f38410d), 31, this.f38411e), 31, this.f38412f), 31, this.f38413g), 31, this.f38414h), 31, this.f38415i)) * 31, 31, this.f38417k);
    }

    public final String toString() {
        return "Channel(id=" + this.f38407a + ", key=" + this.f38408b + ", name=" + this.f38409c + ", logo=" + this.f38410d + ", category=" + this.f38411e + ", country=" + this.f38412f + ", guideId=" + this.f38413g + ", variants=" + this.f38414h + ", searchText=" + this.f38415i + ", daddyIds=" + this.f38416j + ", availabilityMessage=" + this.f38417k + ", famelackIds=" + this.f38418l + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ C9142Q3(int r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.util.List r24, java.lang.String r25, java.util.Set r26, java.lang.String r27, java.util.Set r28, int r29) {
        /*
            r16 = this;
            r0 = r29
            r1 = r0 & 256(0x100, float:3.59E-43)
            java.lang.String r2 = ""
            if (r1 == 0) goto La
            r12 = r2
            goto Lc
        La:
            r12 = r25
        Lc:
            r1 = r0 & 512(0x200, float:7.17E-43)
            F6.B r3 = p050F6.C1120B.f3914m
            if (r1 == 0) goto L14
            r13 = r3
            goto L16
        L14:
            r13 = r26
        L16:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L1c
            r14 = r2
            goto L1e
        L1c:
            r14 = r27
        L1e:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L36
            r15 = r3
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r10 = r23
            r11 = r24
            r3 = r16
            goto L4a
        L36:
            r15 = r28
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r10 = r23
            r11 = r24
        L4a:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p320k5.C9142Q3.<init>(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.util.Set, java.lang.String, java.util.Set, int):void");
    }
}
