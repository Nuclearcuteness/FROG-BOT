package p091K4;

import android.content.Context;
import java.io.File;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;

/* renamed from: K4.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C2363b implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f8499m;

    /* renamed from: n */
    public final /* synthetic */ Context f8500n;

    public /* synthetic */ C2363b(Context context, int i8) {
        this.f8499m = i8;
        this.f8500n = context;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f8499m) {
            case 0:
                return this.f8500n.getSharedPreferences("allanime_protocol", 0);
            default:
                Context context = this.f8500n;
                AbstractC5444k.m9025e(context);
                String concat = "anilili_settings".concat(".preferences_pb");
                AbstractC5444k.m9028h(concat, "fileName");
                return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(concat));
        }
    }
}
