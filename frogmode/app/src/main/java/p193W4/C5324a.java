package p193W4;

import org.json.JSONArray;
import org.json.JSONObject;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: W4.a */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5324a implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f21566m;

    /* renamed from: n */
    public final /* synthetic */ JSONArray f21567n;

    public /* synthetic */ C5324a(JSONArray jSONArray, int i8) {
        this.f21566m = i8;
        this.f21567n = jSONArray;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8 = this.f21566m;
        int intValue = ((Integer) obj).intValue();
        switch (i8) {
            case 0:
                JSONArray jSONArray = this.f21567n;
                if (jSONArray != null) {
                    return jSONArray.optJSONObject(intValue);
                }
                return null;
            case 1:
                String optString = this.f21567n.optString(intValue);
                AbstractC5444k.m9027g(optString, "optString(...)");
                return optString;
            case 2:
                String optString2 = this.f21567n.optString(intValue);
                AbstractC5444k.m9027g(optString2, "optString(...)");
                return optString2;
            default:
                JSONObject optJSONObject = this.f21567n.optJSONObject(intValue);
                String optString3 = optJSONObject != null ? optJSONObject.optString("text") : null;
                return optString3 == null ? "" : optString3;
        }
    }
}
