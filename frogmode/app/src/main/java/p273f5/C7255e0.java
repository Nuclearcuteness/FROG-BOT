package p273f5;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p070I0.C1554K;
import p091K4.C2598ra;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3448t1;
import p125O4.C3444s1;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;

/* renamed from: f5.e0 */
/* loaded from: classes3.dex */
public final class C7255e0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f29499q;

    /* renamed from: r */
    public final /* synthetic */ C3679c f29500r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7255e0(InterfaceC2717d interfaceC2717d, C3679c c3679c, Context context) {
        super(2, interfaceC2717d);
        this.f29499q = context;
        this.f29500r = c3679c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7255e0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7255e0(interfaceC2717d, this.f29500r, this.f29499q);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008f, code lost:
    
        if (r7 != null) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11, types: [O4.s1] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        String str;
        Object m7903z2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        boolean m6847i = this.f29500r.m6847i();
        Set set = AbstractC3448t1.f12446a;
        Context context = this.f29499q;
        PackageManager packageManager = context.getPackageManager();
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse("http://127.0.0.1/video"), "video/*");
            intent.addCategory("android.intent.category.DEFAULT");
            m7903z = packageManager.queryIntentActivities(intent, 65536);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Object obj2 = C1157z.f3959m;
        if (m7903z instanceof C0913l) {
            m7903z = obj2;
        }
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : (List) m7903z) {
            AbstractC5444k.m9025e(resolveInfo);
            AbstractC5444k.m9025e(packageManager);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (activityInfo != null && (str = activityInfo.packageName) != null) {
                if (AbstractC7049p.m12354c1(str)) {
                    str = null;
                }
                if (str != null) {
                    try {
                        m7903z2 = resolveInfo.loadLabel(packageManager).toString();
                    } catch (Throwable th2) {
                        m7903z2 = AbstractC4759u.m7903z(th2);
                    }
                    if (m7903z2 instanceof C0913l) {
                        m7903z2 = null;
                    }
                    String str2 = (String) m7903z2;
                    if (str2 != null) {
                        r7 = AbstractC7049p.m12354c1(str2) ? null : str2;
                    }
                    r7 = str;
                    r7 = new C3444s1(str, r7, AbstractC3448t1.f12446a.contains(str));
                }
            }
            if (r7 != null) {
                arrayList.add(r7);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj3 = arrayList.get(i9);
            i9++;
            if (hashSet.add(((C3444s1) obj3).f12438a)) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i8 < size2) {
            Object obj4 = arrayList2.get(i8);
            i8++;
            C3444s1 c3444s1 = (C3444s1) obj4;
            if (!c3444s1.f12438a.equals(context.getPackageName()) && !AbstractC3448t1.f12447b.contains(c3444s1.f12438a)) {
                arrayList3.add(obj4);
            }
        }
        return AbstractC1147p.m2324j1(arrayList3, new C1554K(22, new C2598ra(1, m6847i)));
    }
}
