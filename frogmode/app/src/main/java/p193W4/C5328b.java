package p193W4;

import org.json.JSONObject;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: W4.b */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5328b implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f21582m;

    /* renamed from: n */
    public final /* synthetic */ JSONObject f21583n;

    public /* synthetic */ C5328b(JSONObject jSONObject, int i8) {
        this.f21582m = i8;
        this.f21583n = jSONObject;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        String str = (String) obj;
        switch (this.f21582m) {
            case 0:
                String optString = this.f21583n.optString(str);
                AbstractC5444k.m9025e(optString);
                if (AbstractC7049p.m12354c1(optString) || optString.equals("null")) {
                    return null;
                }
                return optString;
            case 1:
                JSONObject optJSONObject = this.f21583n.optJSONObject(str);
                if (optJSONObject != null) {
                    return optJSONObject.optString("name");
                }
                return null;
            default:
                AbstractC5444k.m9028h(str, "it");
                Object opt = this.f21583n.opt(str);
                if (opt instanceof String) {
                    return (String) opt;
                }
                return null;
        }
    }
}
