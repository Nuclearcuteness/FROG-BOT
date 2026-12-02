package p285h;

import android.content.Context;
import android.content.Intent;
import p129P.AbstractC3487a;
import p189W0.C5179E;
import p195W6.AbstractC5444k;

/* renamed from: h.a */
/* loaded from: classes3.dex */
public final class C7520a extends AbstractC3487a {

    /* renamed from: e */
    public final String f30992e;

    public C7520a(String str) {
        this.f30992e = str;
    }

    @Override // p129P.AbstractC3487a
    /* renamed from: K */
    public final Intent mo3605K(Context context, Object obj) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "input");
        Intent putExtra = new Intent("android.intent.action.CREATE_DOCUMENT").setType(this.f30992e).putExtra("android.intent.extra.TITLE", str);
        AbstractC5444k.m9027g(putExtra, "Intent(Intent.ACTION_CRE…ntent.EXTRA_TITLE, input)");
        return putExtra;
    }

    @Override // p129P.AbstractC3487a
    /* renamed from: S */
    public final C5179E mo3606S(Context context, Object obj) {
        AbstractC5444k.m9028h((String) obj, "input");
        return null;
    }

    @Override // p129P.AbstractC3487a
    /* renamed from: W */
    public final Object mo3607W(Intent intent, int i8) {
        if (i8 != -1) {
            intent = null;
        }
        if (intent != null) {
            return intent.getData();
        }
        return null;
    }
}
