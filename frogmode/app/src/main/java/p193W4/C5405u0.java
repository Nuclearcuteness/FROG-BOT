package p193W4;

import android.content.Context;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p059G6.C1329g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9300h2;
import p320k5.EnumC9266d8;

/* renamed from: W4.u0 */
/* loaded from: classes3.dex */
public final class C5405u0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f21986q;

    /* renamed from: r */
    public Object f21987r;

    /* renamed from: s */
    public Object f21988s;

    /* renamed from: t */
    public Serializable f21989t;

    /* renamed from: u */
    public int f21990u;

    /* renamed from: v */
    public final /* synthetic */ List f21991v;

    /* renamed from: w */
    public final /* synthetic */ String f21992w;

    /* renamed from: x */
    public final /* synthetic */ C5359i2 f21993x;

    /* renamed from: y */
    public final /* synthetic */ int f21994y;

    /* renamed from: z */
    public final /* synthetic */ Context f21995z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5405u0(List list, String str, C5359i2 c5359i2, int i8, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21991v = list;
        this.f21992w = str;
        this.f21993x = c5359i2;
        this.f21994y = i8;
        this.f21995z = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5405u0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5405u0(this.f21991v, this.f21992w, this.f21993x, this.f21994y, this.f21995z, interfaceC2717d);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:30|31|32|33|(2:35|26)(5:36|37|(1:(1:40)(4:42|19|20|(0)(0)))|12|13)) */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0178, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0170, code lost:
    
        if (r0 == r3) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x017a, code lost:
    
        r11 = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x012d A[Catch: Exception -> 0x0033, CancellationException -> 0x0037, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0037, blocks: (B:8:0x0029, B:12:0x017c, B:23:0x010b, B:27:0x0120, B:30:0x012d, B:33:0x013e, B:37:0x014d, B:40:0x0160, B:50:0x0052, B:53:0x0068), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0198  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x012c -> B:20:0x00ff). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x013e -> B:16:0x0178). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x015c -> B:12:0x017c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0170 -> B:10:0x0173). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0034 -> B:18:0x0192). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Iterator it;
        Object obj2;
        C5414x c5414x;
        C5411w c5411w;
        Map map;
        EnumC9266d8 enumC9266d8;
        EnumC9266d8 enumC9266d82;
        Object obj3;
        C5411w c5411w2;
        String str;
        C5411w c5411w3;
        Object obj4;
        int i8 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f21990u;
        C5359i2 c5359i2 = this.f21993x;
        Context context = this.f21995z;
        int i10 = this.f21994y;
        try {
            try {
            } catch (CancellationException e3) {
                throw e3;
            }
        } catch (Exception e8) {
            e = e8;
            enumC9266d82 = AbstractC9300h2.m15451b(e);
            i8 = 1;
            if (!it.hasNext()) {
            }
        }
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = this.f21991v;
            if (list.isEmpty()) {
                return new C5295Q(false, 0, null, EnumC9266d8.f39053n, 6);
            }
            C5411w[] c5411wArr = new C5411w[4];
            String str2 = this.f21992w;
            if (str2 != null) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj4 = null;
                        break;
                    }
                    obj4 = it2.next();
                    if (AbstractC5444k.m9023c(((C5411w) obj4).f22018b, str2)) {
                        break;
                    }
                }
                c5411w3 = (C5411w) obj4;
            } else {
                c5411w3 = null;
            }
            c5411wArr[0] = c5411w3;
            c5411wArr[1] = AbstractC1147p.m2301M0(list);
            c5411wArr[2] = AbstractC1147p.m2302N0(AbstractC1148q.m2344g0(list) / 2, list);
            c5411wArr[3] = AbstractC1147p.m2308T0(list);
            ArrayList m2276j0 = AbstractC1145n.m2276j0(c5411wArr);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            int size = m2276j0.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj5 = m2276j0.get(i11);
                i11++;
                if (hashSet.add(((C5411w) obj5).f22018b)) {
                    arrayList.add(obj5);
                }
            }
            List m2326l1 = AbstractC1147p.m2326l1(arrayList, 3);
            EnumC9266d8 enumC9266d83 = EnumC9266d8.f39063x;
            it = m2326l1.iterator();
            enumC9266d82 = enumC9266d83;
            if (!it.hasNext()) {
            }
        } else if (i9 == 1) {
            c5411w2 = (C5411w) this.f21988s;
            it = (Iterator) this.f21987r;
            enumC9266d82 = (EnumC9266d8) this.f21986q;
            AbstractC4759u.m7881Y(obj);
            obj3 = obj;
            C5414x c5414x2 = (C5414x) obj3;
            str = (String) AbstractC1147p.m2302N0(i10, c5414x2.f22029a);
            if (str == null) {
            }
        } else {
            if (i9 == 2) {
                map = (Map) this.f21989t;
                c5414x = (C5414x) this.f21988s;
                C5411w c5411w4 = (C5411w) this.f21987r;
                it = (Iterator) this.f21986q;
                AbstractC4759u.m7881Y(obj);
                c5411w = c5411w4;
                obj2 = obj;
                enumC9266d8 = (EnumC9266d8) obj2;
                String str3 = (String) c5414x.f22030b.get(new Integer(i10));
                if (enumC9266d8 != null) {
                }
                return new C5295Q(true, c5414x.f22029a.size(), c5411w.f22018b, null, 8);
            }
            if (i9 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            EnumC9266d8 enumC9266d84 = (EnumC9266d8) this.f21989t;
            c5414x = (C5414x) this.f21988s;
            C5411w c5411w5 = (C5411w) this.f21987r;
            it = (Iterator) this.f21986q;
            AbstractC4759u.m7881Y(obj);
            c5411w = c5411w5;
            enumC9266d8 = enumC9266d84;
            Object m8758e = obj;
            if (m8758e == null) {
                return new C5295Q(true, c5414x.f22029a.size(), c5411w.f22018b, null, 8);
            }
            enumC9266d82 = enumC9266d8;
            i8 = 1;
            if (!it.hasNext()) {
                c5411w2 = (C5411w) it.next();
                C5257D0 c5257d0 = C5257D0.f21180a;
                this.f21986q = enumC9266d82;
                this.f21987r = it;
                this.f21988s = c5411w2;
                this.f21989t = null;
                this.f21990u = i8;
                obj3 = C5257D0.f21180a.m8775t(c5359i2, c5411w2, false, this);
                if (obj3 == enumC2975a) {
                    return enumC2975a;
                }
                C5414x c5414x22 = (C5414x) obj3;
                str = (String) AbstractC1147p.m2302N0(i10, c5414x22.f22029a);
                if (str == null) {
                    C5257D0 c5257d02 = C5257D0.f21180a;
                    C1329g m8766n = C5257D0.m8766n(c5359i2, c5411w2.f22018b);
                    this.f21986q = it;
                    this.f21987r = c5411w2;
                    this.f21988s = c5414x22;
                    this.f21989t = m8766n;
                    this.f21990u = 2;
                    obj2 = C5257D0.m8758e(context, str, m8766n, this);
                    if (obj2 == enumC2975a) {
                        return enumC2975a;
                    }
                    c5411w = c5411w2;
                    map = m8766n;
                    c5414x = c5414x22;
                    enumC9266d8 = (EnumC9266d8) obj2;
                    String str32 = (String) c5414x.f22030b.get(new Integer(i10));
                    if (enumC9266d8 != null) {
                        if (str32 != null) {
                            C5257D0 c5257d03 = C5257D0.f21180a;
                            this.f21986q = it;
                            this.f21987r = c5411w;
                            this.f21988s = c5414x;
                            this.f21989t = enumC9266d8;
                            this.f21990u = 3;
                            m8758e = C5257D0.m8758e(context, str32, map, this);
                        } else {
                            enumC9266d82 = enumC9266d8;
                            i8 = 1;
                            if (!it.hasNext()) {
                            }
                        }
                    }
                    return new C5295Q(true, c5414x.f22029a.size(), c5411w.f22018b, null, 8);
                }
                if (!it.hasNext()) {
                    return new C5295Q(false, 0, null, enumC9266d82, 6);
                }
            }
        }
    }
}
