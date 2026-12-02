package p304j$.util.stream;

import java.util.EnumMap;
import p304j$.util.Map;
import p304j$.util.Spliterator;
import p304j$.util.function.C8572h;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DISTINCT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: j$.util.stream.V2 */
/* loaded from: classes2.dex */
public final class EnumC8693V2 {
    public static final EnumC8693V2 DISTINCT;
    public static final EnumC8693V2 ORDERED;
    public static final EnumC8693V2 SHORT_CIRCUIT;
    public static final EnumC8693V2 SIZED;
    public static final EnumC8693V2 SORTED;

    /* renamed from: f */
    public static final int f36738f;

    /* renamed from: g */
    public static final int f36739g;

    /* renamed from: h */
    public static final int f36740h;

    /* renamed from: i */
    public static final int f36741i;

    /* renamed from: j */
    public static final int f36742j;

    /* renamed from: k */
    public static final int f36743k;

    /* renamed from: l */
    public static final int f36744l;

    /* renamed from: m */
    public static final int f36745m;

    /* renamed from: n */
    public static final int f36746n;

    /* renamed from: o */
    public static final int f36747o;

    /* renamed from: p */
    public static final int f36748p;

    /* renamed from: q */
    public static final int f36749q;

    /* renamed from: r */
    public static final int f36750r;

    /* renamed from: s */
    public static final int f36751s;

    /* renamed from: t */
    public static final int f36752t;

    /* renamed from: u */
    public static final int f36753u;

    /* renamed from: v */
    public static final /* synthetic */ EnumC8693V2[] f36754v;

    /* renamed from: a */
    public final EnumMap f36755a;

    /* renamed from: b */
    public final int f36756b;

    /* renamed from: c */
    public final int f36757c;

    /* renamed from: d */
    public final int f36758d;

    /* renamed from: e */
    public final int f36759e;

    public static EnumC8693V2 valueOf(String str) {
        return (EnumC8693V2) Enum.valueOf(EnumC8693V2.class, str);
    }

    public static EnumC8693V2[] values() {
        return (EnumC8693V2[]) f36754v.clone();
    }

    static {
        EnumC8688U2 enumC8688U2 = EnumC8688U2.SPLITERATOR;
        C8572h m14544w = m14544w(enumC8688U2);
        EnumC8688U2 enumC8688U22 = EnumC8688U2.STREAM;
        m14544w.m14457b(enumC8688U22);
        EnumC8688U2 enumC8688U23 = EnumC8688U2.f36725OP;
        ((EnumMap) m14544w.f36552b).put((EnumMap) enumC8688U23, (EnumC8688U2) 3);
        EnumC8693V2 enumC8693V2 = new EnumC8693V2("DISTINCT", 0, 0, m14544w);
        DISTINCT = enumC8693V2;
        C8572h m14544w2 = m14544w(enumC8688U2);
        m14544w2.m14457b(enumC8688U22);
        ((EnumMap) m14544w2.f36552b).put((EnumMap) enumC8688U23, (EnumC8688U2) 3);
        EnumC8693V2 enumC8693V22 = new EnumC8693V2("SORTED", 1, 1, m14544w2);
        SORTED = enumC8693V22;
        C8572h m14544w3 = m14544w(enumC8688U2);
        m14544w3.m14457b(enumC8688U22);
        EnumMap enumMap = (EnumMap) m14544w3.f36552b;
        enumMap.put((EnumMap) enumC8688U23, (EnumC8688U2) 3);
        EnumC8688U2 enumC8688U24 = EnumC8688U2.TERMINAL_OP;
        enumMap.put((EnumMap) enumC8688U24, (EnumC8688U2) 2);
        EnumC8688U2 enumC8688U25 = EnumC8688U2.UPSTREAM_TERMINAL_OP;
        enumMap.put((EnumMap) enumC8688U25, (EnumC8688U2) 2);
        EnumC8693V2 enumC8693V23 = new EnumC8693V2("ORDERED", 2, 2, m14544w3);
        ORDERED = enumC8693V23;
        C8572h m14544w4 = m14544w(enumC8688U2);
        m14544w4.m14457b(enumC8688U22);
        ((EnumMap) m14544w4.f36552b).put((EnumMap) enumC8688U23, (EnumC8688U2) 2);
        EnumC8693V2 enumC8693V24 = new EnumC8693V2("SIZED", 3, 3, m14544w4);
        SIZED = enumC8693V24;
        C8572h m14544w5 = m14544w(enumC8688U23);
        m14544w5.m14457b(enumC8688U24);
        int i8 = 0;
        EnumC8693V2 enumC8693V25 = new EnumC8693V2("SHORT_CIRCUIT", 4, 12, m14544w5);
        SHORT_CIRCUIT = enumC8693V25;
        f36754v = new EnumC8693V2[]{enumC8693V2, enumC8693V22, enumC8693V23, enumC8693V24, enumC8693V25};
        f36738f = m14542q(enumC8688U2);
        f36739g = m14542q(enumC8688U22);
        f36740h = m14542q(enumC8688U23);
        m14542q(enumC8688U24);
        m14542q(enumC8688U25);
        for (EnumC8693V2 enumC8693V26 : values()) {
            i8 |= enumC8693V26.f36759e;
        }
        f36741i = i8;
        int i9 = f36739g;
        f36742j = i9;
        int i10 = i9 << 1;
        f36743k = i10;
        f36744l = i9 | i10;
        EnumC8693V2 enumC8693V27 = DISTINCT;
        f36745m = enumC8693V27.f36757c;
        f36746n = enumC8693V27.f36758d;
        EnumC8693V2 enumC8693V28 = SORTED;
        f36747o = enumC8693V28.f36757c;
        f36748p = enumC8693V28.f36758d;
        EnumC8693V2 enumC8693V29 = ORDERED;
        f36749q = enumC8693V29.f36757c;
        f36750r = enumC8693V29.f36758d;
        EnumC8693V2 enumC8693V210 = SIZED;
        f36751s = enumC8693V210.f36757c;
        f36752t = enumC8693V210.f36758d;
        f36753u = SHORT_CIRCUIT.f36757c;
    }

    /* renamed from: w */
    public static C8572h m14544w(EnumC8688U2 enumC8688U2) {
        C8572h c8572h = new C8572h(new EnumMap(EnumC8688U2.class), 8);
        c8572h.m14457b(enumC8688U2);
        return c8572h;
    }

    public EnumC8693V2(String str, int i8, int i9, C8572h c8572h) {
        EnumC8688U2[] values = EnumC8688U2.values();
        int length = values.length;
        int i10 = 0;
        while (true) {
            EnumMap enumMap = (EnumMap) c8572h.f36552b;
            if (i10 < length) {
                Map.EL.putIfAbsent(enumMap, values[i10], 0);
                i10++;
            } else {
                this.f36755a = enumMap;
                int i11 = i9 * 2;
                this.f36756b = i11;
                this.f36757c = 1 << i11;
                this.f36758d = 2 << i11;
                this.f36759e = 3 << i11;
                return;
            }
        }
    }

    /* renamed from: t */
    public final boolean m14545t(int i8) {
        return (i8 & this.f36759e) == this.f36757c;
    }

    /* renamed from: q */
    public static int m14542q(EnumC8688U2 enumC8688U2) {
        int i8 = 0;
        for (EnumC8693V2 enumC8693V2 : values()) {
            i8 |= ((Integer) enumC8693V2.f36755a.get(enumC8688U2)).intValue() << enumC8693V2.f36756b;
        }
        return i8;
    }

    /* renamed from: o */
    public static int m14541o(int i8, int i9) {
        int i10;
        if (i8 == 0) {
            i10 = f36741i;
        } else {
            i10 = ~(((f36742j & i8) << 1) | i8 | ((f36743k & i8) >> 1));
        }
        return i8 | (i9 & i10);
    }

    /* renamed from: s */
    public static int m14543s(Spliterator spliterator) {
        int characteristics = spliterator.characteristics();
        int i8 = characteristics & 4;
        int i9 = f36738f;
        return (i8 == 0 || spliterator.getComparator() == null) ? characteristics & i9 : characteristics & i9 & (-5);
    }
}
