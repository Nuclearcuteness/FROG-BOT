package p320k5;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.UriPermission;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p423w7.C11862s;

/* renamed from: k5.u2 */
/* loaded from: classes3.dex */
public final class C9422u2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f39783q;

    /* renamed from: r */
    public final /* synthetic */ String f39784r;

    /* renamed from: s */
    public final /* synthetic */ String f39785s;

    /* renamed from: t */
    public final /* synthetic */ int f39786t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9422u2(Context context, String str, String str2, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39783q = context;
        this.f39784r = str;
        this.f39785s = str2;
        this.f39786t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9422u2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9422u2(this.f39783q, this.f39784r, this.f39785s, this.f39786t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object obj2;
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C11862s c11862s = AbstractC9037E6.f37813a;
        EnumC9062H4 enumC9062H4 = EnumC9062H4.f37943x;
        Context context = this.f39783q;
        Iterator it = AbstractC9037E6.m15138g(context, enumC9062H4).iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            String str = this.f39785s;
            String str2 = this.f39784r;
            Object obj3 = null;
            if (!hasNext) {
                SharedPreferences m15187r = AbstractC9053G4.m15187r(context, EnumC9062H4.f37943x);
                C11862s c11862s2 = AbstractC9220Z1.f38865a;
                Iterator it2 = AbstractC9220Z1.m15382a(m15187r.getString("items", null)).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it2.next();
                    C9132P2 c9132p2 = (C9132P2) obj2;
                    if (AbstractC7056w.m12391I0(c9132p2.f38365p, "document:", false)) {
                        C9042F2 c9042f2 = C9042F2.f37831a;
                        if (C9042F2.m15153p(c9132p2.f38352c, c9132p2.f38367r, str2, str)) {
                            int i9 = this.f39786t;
                            if (i9 <= 0 || (i8 = c9132p2.f38371v) == 0 || Math.abs(i9 - i8) <= 6) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                C9132P2 c9132p22 = (C9132P2) obj2;
                if (c9132p22 != null) {
                    Uri parse = Uri.parse(c9132p22.f38366q);
                    if (AbstractC5444k.m9023c(parse.getScheme(), "content")) {
                        List<UriPermission> persistedUriPermissions = context.getContentResolver().getPersistedUriPermissions();
                        AbstractC5444k.m9027g(persistedUriPermissions, "getPersistedUriPermissions(...)");
                        List<UriPermission> list = persistedUriPermissions;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it3 = list.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                UriPermission uriPermission = (UriPermission) it3.next();
                                if (uriPermission.isReadPermission() && AbstractC5444k.m9023c(uriPermission.getUri(), parse)) {
                                    AssetFileDescriptor openAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(parse, "r");
                                    if (openAssetFileDescriptor != null) {
                                        String str3 = this.f39784r;
                                        String str4 = this.f39785s;
                                        try {
                                            String uri = parse.toString();
                                            AbstractC5444k.m9027g(uri, "toString(...)");
                                            C9321j3 c9321j3 = new C9321j3(str3, str4, uri, c9132p22.f38361l, null, null, null, null, 176);
                                            openAssetFileDescriptor.close();
                                            return c9321j3;
                                        } finally {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return null;
            }
            C9462y6 c9462y6 = (C9462y6) it.next();
            if (c9462y6.f39956j && !c9462y6.m15699b()) {
                Iterator it4 = c9462y6.f39951e.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    Object next = it4.next();
                    C9162S6 c9162s6 = (C9162S6) next;
                    if (AbstractC5444k.m9023c(c9162s6.f38517a, "audio")) {
                        C9042F2 c9042f22 = C9042F2.f37831a;
                        String str5 = c9162s6.f38524h;
                        if (AbstractC7049p.m12354c1(str5)) {
                            str5 = c9462y6.f39950d;
                        }
                        String str6 = c9162s6.f38526j;
                        if (AbstractC7049p.m12354c1(str6)) {
                            str6 = c9462y6.f39948b.f38367r;
                        }
                        if (C9042F2.m15153p(str5, str6, str2, str)) {
                            obj3 = next;
                            break;
                        }
                    }
                }
                C9162S6 c9162s62 = (C9162S6) obj3;
                if (c9162s62 != null) {
                    return new C9321j3(this.f39784r, this.f39785s, AbstractC9037E6.m15140i(context, c9462y6, c9162s62), AbstractC9037E6.m15139h(context, c9462y6).f38361l, c9162s62.f38527k, null, null, null, 160);
                }
            }
        }
    }
}
