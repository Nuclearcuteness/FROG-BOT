package p091K4;

import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.KSerializer;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p247c4.C6507p;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p304j$.time.Instant;
import p304j$.time.OffsetDateTime;
import p423w7.C11862s;

/* renamed from: K4.E8 */
/* loaded from: classes3.dex */
public final class C2058E8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public List f7477q;

    /* renamed from: r */
    public C11862s f7478r;

    /* renamed from: s */
    public KSerializer f7479s;

    /* renamed from: t */
    public int f7480t;

    /* renamed from: u */
    public int f7481u;

    /* renamed from: v */
    public final /* synthetic */ C6507p f7482v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2058E8(C6507p c6507p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7482v = c6507p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2058E8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2058E8(this.f7482v, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0085  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0068 -> B:5:0x006d). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        String m8442m;
        List list;
        int i8;
        Object m7903z;
        String str;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f7481u;
        C6507p c6507p = this.f7482v;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            ArrayList arrayList = new ArrayList();
            m8442m = AbstractC5147m.m8442m((String) c6507p.f26252d, "/users/@me/animelist?fields=list_status{status,score,num_episodes_watched,is_rewatching,num_times_rewatched,updated_at,tags},num_episodes&limit=1000&nsfw=true");
            list = arrayList;
            i8 = 0;
            if (m8442m != null) {
            }
            return list;
        }
        if (i9 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i10 = this.f7480t;
        KSerializer kSerializer = this.f7479s;
        C11862s c11862s = this.f7478r;
        list = this.f7477q;
        AbstractC4759u.m7881Y(obj);
        int i11 = i10;
        C11862s c11862s2 = c11862s;
        KSerializer serializer = kSerializer;
        Object m11368a = obj;
        C2253S8 c2253s8 = (C2253S8) c11862s2.m19038b((String) m11368a, serializer);
        for (C2212P8 c2212p8 : c2253s8.f8179a) {
            C2293V8 c2293v8 = c2212p8.f8047b;
            if (c2293v8 != null) {
                String str2 = c2293v8.f8304f;
                String obj2 = str2 != null ? AbstractC7049p.m12333E1(str2).toString() : null;
                if (obj2 == null) {
                    obj2 = "";
                }
                String str3 = obj2;
                long j8 = 0;
                if (str3.length() != 0) {
                    try {
                        m7903z = Long.valueOf(OffsetDateTime.parse(str3).toEpochSecond());
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    if (C0914m.m1988a(m7903z) != null) {
                        try {
                            m7903z = Long.valueOf(Instant.parse(str3).getEpochSecond());
                        } catch (Throwable th2) {
                            m7903z = AbstractC4759u.m7903z(th2);
                        }
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = 0L;
                    }
                    j8 = ((Number) m7903z).longValue();
                }
                long j9 = j8;
                List list2 = list;
                C2666w8 c2666w8 = c2212p8.f8046a;
                int i12 = c2666w8.f9540a;
                Integer num = c2666w8.f9542c;
                Integer num2 = (num == null || num.intValue() <= 0) ? null : num;
                if (c2293v8.f8302d) {
                    str = "REPEATING";
                } else {
                    String str4 = c2293v8.f8299a;
                    str = AbstractC5444k.m9023c(str4, "watching") ? "CURRENT" : AbstractC5444k.m9023c(str4, "completed") ? "COMPLETED" : AbstractC5444k.m9023c(str4, "on_hold") ? "PAUSED" : AbstractC5444k.m9023c(str4, "dropped") ? "DROPPED" : "PLANNING";
                }
                list2.add(new C2170M8(i12, c2666w8.f9541b, num2, str, c2293v8.f8301c, c2293v8.f8300b, j9, c2293v8.f8305g));
            }
        }
        C2332Y8 c2332y8 = c2253s8.f8180b;
        m8442m = c2332y8 == null ? c2332y8.f8412a : null;
        i8 = i11 + 1;
        if (m8442m != null || i8 >= 5) {
            return list;
        }
        C11862s c11862s3 = (C11862s) c6507p.f26250b;
        serializer = C2253S8.Companion.serializer();
        this.f7477q = list;
        this.f7478r = c11862s3;
        this.f7479s = serializer;
        this.f7480t = i8;
        this.f7481u = 1;
        m11368a = C6507p.m11368a(c6507p, m8442m, this);
        if (m11368a == enumC2975a) {
            return enumC2975a;
        }
        i11 = i8;
        c11862s2 = c11862s3;
        C2253S8 c2253s82 = (C2253S8) c11862s2.m19038b((String) m11368a, serializer);
        while (r8.hasNext()) {
        }
        C2332Y8 c2332y82 = c2253s82.f8180b;
        if (c2332y82 == null) {
        }
        i8 = i11 + 1;
        if (m8442m != null) {
        }
        return list;
    }
}
