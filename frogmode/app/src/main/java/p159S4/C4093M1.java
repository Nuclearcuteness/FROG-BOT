package p159S4;

import com.anilili.data.model.EpisodeItem;
import java.util.Iterator;
import java.util.List;
import p017C.C0396I;
import p039E4.C0799B;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: S4.M1 */
/* loaded from: classes3.dex */
public final class C4093M1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f15005q;

    /* renamed from: r */
    public final /* synthetic */ String f15006r;

    /* renamed from: s */
    public final /* synthetic */ List f15007s;

    /* renamed from: t */
    public final /* synthetic */ C0799B f15008t;

    /* renamed from: u */
    public final /* synthetic */ C0396I f15009u;

    /* renamed from: v */
    public final /* synthetic */ int f15010v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4093M1(String str, List list, C0799B c0799b, C0396I c0396i, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15006r = str;
        this.f15007s = list;
        this.f15008t = c0799b;
        this.f15009u = c0396i;
        this.f15010v = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4093M1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4093M1(this.f15006r, this.f15007s, this.f15008t, this.f15009u, this.f15010v, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0091, code lost:
    
        if (r3 < 0) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f15005q;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = this.f15007s;
            int i10 = -1;
            String str = this.f15006r;
            if (str != null) {
                Iterator it = list.iterator();
                int i11 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i11 = -1;
                        break;
                    }
                    if (AbstractC5444k.m9023c(((EpisodeItem) it.next()).getPipeId(), str)) {
                        break;
                    }
                    i11++;
                }
                Integer num = new Integer(i11);
                if (num.intValue() < 0) {
                    num = null;
                }
                if (num != null) {
                    i8 = num.intValue();
                    if (i8 >= 0) {
                        int i12 = i8 != 0 ? i8 + this.f15010v : 0;
                        this.f15005q = 1;
                        if (C0396I.m958j(i12, this.f15009u, this) == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                }
            }
            C0799B c0799b = this.f15008t;
            Double d8 = c0799b != null ? new Double(c0799b.f2864d) : null;
            float f8 = AbstractC4107R1.f15105a;
            if (!list.isEmpty()) {
                if (list.size() > 6) {
                    Iterator it2 = list.iterator();
                    int i13 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (AbstractC5444k.m9021a(((EpisodeItem) it2.next()).getNumber(), d8)) {
                            i10 = i13;
                            break;
                        }
                        i13++;
                    }
                }
                i10 = 0;
            }
            i8 = i10;
            if (i8 >= 0) {
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
