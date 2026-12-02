package p320k5;

import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5457x;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p313j7.InterfaceC8951i;

/* renamed from: k5.F3 */
/* loaded from: classes3.dex */
public final class C9043F3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f37841q;

    /* renamed from: r */
    public final /* synthetic */ Set f37842r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC8951i f37843s;

    /* renamed from: t */
    public final /* synthetic */ C5457x f37844t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9043F3(Set set, InterfaceC8951i interfaceC8951i, C5457x c5457x, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37842r = set;
        this.f37843s = interfaceC8951i;
        this.f37844t = c5457x;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9043F3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9043F3(this.f37842r, this.f37843s, this.f37844t, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x002b -> B:5:0x002e). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37841q;
        Set set = this.f37842r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!set.isEmpty()) {
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        C0911j c0911j = (C0911j) obj;
        String str = (String) c0911j.f3268m;
        Object obj2 = ((C0914m) c0911j.f3269n).f3271m;
        set.remove(str);
        if (obj2 instanceof C0913l) {
            obj2 = null;
        }
        C9423u3 c9423u3 = (C9423u3) obj2;
        if (c9423u3 != null && (c9423u3.f39790d || AbstractC7049p.m12340O0(str, "/plus/", false))) {
            this.f37844t.f22113m = c9423u3;
            return C0900B.f3255a;
        }
        if (!set.isEmpty()) {
            this.f37841q = 1;
            obj = this.f37843s.mo14930d(this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            C0911j c0911j2 = (C0911j) obj;
            String str2 = (String) c0911j2.f3268m;
            Object obj22 = ((C0914m) c0911j2.f3269n).f3271m;
            set.remove(str2);
            if (obj22 instanceof C0913l) {
            }
            C9423u3 c9423u32 = (C9423u3) obj22;
            if (c9423u32 != null) {
                this.f37844t.f22113m = c9423u32;
            }
            if (!set.isEmpty()) {
            }
        }
        return C0900B.f3255a;
    }
}
