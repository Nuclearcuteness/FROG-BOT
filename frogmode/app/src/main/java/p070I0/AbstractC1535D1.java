package p070I0;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.frogmode.skeleton.R;
import java.util.LinkedHashMap;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p188W.AbstractC5161t;
import p210Y3.C5755l;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7640H0;
import p313j7.C8947e;
import p322k7.AbstractC9502Z;
import p322k7.C9522j0;
import p322k7.InterfaceC9524k0;
import p333m0.AbstractC10102f;
import p340m7.AbstractC10217o;
import p340m7.C10207e;
import p357o7.C10363e;

/* renamed from: I0.D1 */
/* loaded from: classes.dex */
public abstract class AbstractC1535D1 {

    /* renamed from: a */
    public static final LinkedHashMap f5387a = new LinkedHashMap();

    /* renamed from: a */
    public static final InterfaceC9524k0 m3274a(Context context) {
        InterfaceC9524k0 interfaceC9524k0;
        LinkedHashMap linkedHashMap = f5387a;
        synchronized (linkedHashMap) {
            try {
                Object obj = linkedHashMap.get(context);
                if (obj == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    C8947e m6384a = AbstractC3488b.m6384a(-1, 6, null);
                    C5755l c5755l = new C5755l(new C1529B1(contentResolver, uriFor, new C1532C1(m6384a, AbstractC10102f.m16049P(Looper.getMainLooper())), m6384a, context, null));
                    C7640H0 m13223d = AbstractC7635F.m13223d();
                    C10363e c10363e = AbstractC7655P.f31475a;
                    obj = AbstractC9502Z.m15762p(c5755l, new C10207e(AbstractC4759u.m7874R(m13223d, AbstractC10217o.f43607a)), new C9522j0(), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, obj);
                }
                interfaceC9524k0 = (InterfaceC9524k0) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC9524k0;
    }

    /* renamed from: b */
    public static final AbstractC5161t m3275b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof AbstractC5161t) {
            return (AbstractC5161t) tag;
        }
        return null;
    }
}
