package p228a5;

import android.webkit.ValueCallback;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import p041E6.C0913l;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p293h7.C7691l;
import p300i5.C7986U;

/* renamed from: a5.L */
/* loaded from: classes3.dex */
public final class C5942L implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ int f23513a;

    /* renamed from: b */
    public final /* synthetic */ C7691l f23514b;

    public /* synthetic */ C5942L(C7691l c7691l, int i8) {
        this.f23513a = i8;
        this.f23514b = c7691l;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        Object m7903z;
        Object m7903z2;
        switch (this.f23513a) {
            case 0:
                String str = (String) obj;
                C7691l c7691l = this.f23514b;
                if (c7691l.m13314z()) {
                    try {
                        if (str == null) {
                            str = "null";
                        }
                        m7903z = new JSONObject(str);
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    c7691l.mo623k(m7903z);
                    break;
                }
                break;
            default:
                String str2 = (String) obj;
                C7691l c7691l2 = this.f23514b;
                if (c7691l2.m13314z()) {
                    if (str2 != null) {
                        try {
                        } catch (Throwable th2) {
                            m7903z2 = AbstractC4759u.m7903z(th2);
                        }
                        if (!str2.equals("null")) {
                            Object nextValue = new JSONTokener(str2).nextValue();
                            AbstractC5444k.m9026f(nextValue, "null cannot be cast to non-null type kotlin.String");
                            JSONObject jSONObject = new JSONObject((String) nextValue);
                            JSONArray jSONArray = jSONObject.getJSONArray("labels");
                            int i8 = jSONObject.getInt("current");
                            int length = jSONArray.length();
                            ArrayList arrayList = new ArrayList(length);
                            for (int i9 = 0; i9 < length; i9++) {
                                arrayList.add(jSONArray.getString(i9));
                            }
                            m7903z2 = new C7986U(i8, arrayList);
                            r1 = (C7986U) (m7903z2 instanceof C0913l ? null : m7903z2);
                        }
                    }
                    c7691l2.mo623k(r1);
                    break;
                }
                break;
        }
    }
}
