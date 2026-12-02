package p420w4;

import java.util.Map;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.C1134c;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p119N6.C3208b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p395t2.AbstractC10980c;

/* renamed from: w4.M */
/* loaded from: classes3.dex */
public final class C11780M extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C10257p f49929q;

    /* renamed from: r */
    public String f49930r;

    /* renamed from: s */
    public int f49931s;

    /* renamed from: t */
    public int f49932t;

    /* renamed from: u */
    public int f49933u;

    /* renamed from: v */
    public int f49934v;

    /* renamed from: w */
    public /* synthetic */ Object f49935w;

    /* renamed from: x */
    public final /* synthetic */ Map f49936x;

    /* renamed from: y */
    public final /* synthetic */ String f49937y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11780M(InterfaceC2717d interfaceC2717d, String str, Map map) {
        super(2, interfaceC2717d);
        this.f49936x = map;
        this.f49937y = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11780M) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11780M c11780m = new C11780M(interfaceC2717d, this.f49937y, this.f49936x);
        c11780m.f49935w = obj;
        return c11780m;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x009c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0097 -> B:5:0x0098). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        String str;
        Object obj2;
        InterfaceC7631D interfaceC7631D;
        C10257p c10257p;
        String str2;
        int i8;
        int i9;
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f49934v;
        Object obj3 = C0900B.f3255a;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) this.f49935w;
            C3208b c3208b = EnumC11818m0.f50062w;
            C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
            while (true) {
                boolean hasNext = m16464r.hasNext();
                str = this.f49937y;
                if (!hasNext) {
                    obj2 = null;
                    break;
                }
                obj2 = m16464r.next();
                if (((EnumC11818m0) obj2).f50063m.equals(str)) {
                    break;
                }
            }
            EnumC11818m0 enumC11818m0 = (EnumC11818m0) obj2;
            if (enumC11818m0 != null) {
                interfaceC7631D = interfaceC7631D2;
                c10257p = (C10257p) AbstractC1125G.m2222a0(enumC11818m0, this.f49936x);
                str2 = str;
                i8 = 0;
                i9 = 10;
                if (i8 < i9) {
                }
            }
            return obj3;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i8 = this.f49933u;
        int i11 = this.f49932t;
        i9 = this.f49931s;
        str2 = this.f49930r;
        c10257p = this.f49929q;
        interfaceC7631D = (InterfaceC7631D) this.f49935w;
        AbstractC4759u.m7881Y(obj);
        if (i8 == 9) {
            AbstractC10980c.m17938t("TV top navigation focus never attached route=", str2, C3057n0.f11008a);
        }
        i8 = i11 + 1;
        if (i8 < i9) {
            try {
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            c10257p.m16366b();
            m7903z = obj3;
            if (m7903z instanceof C0913l) {
                C11826u c11826u = new C11826u(4);
                this.f49935w = interfaceC7631D;
                this.f49929q = c10257p;
                this.f49930r = str2;
                this.f49931s = i9;
                this.f49932t = i8;
                this.f49933u = i8;
                this.f49934v = 1;
                InterfaceC2723j interfaceC2723j = this.f11112n;
                AbstractC5444k.m9025e(interfaceC2723j);
                if (AbstractC5157r.m8557L(interfaceC2723j).mo3548O(c11826u, this) == enumC2975a) {
                    return enumC2975a;
                }
                i11 = i8;
                if (i8 == 9) {
                }
                i8 = i11 + 1;
                if (i8 < i9) {
                }
            }
        }
        return obj3;
    }
}
