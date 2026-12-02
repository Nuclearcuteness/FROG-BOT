package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import java.io.IOException;
import java.util.ArrayList;
import p038E3.AbstractC0762X;
import p038E3.AbstractC0797z;
import p181V1.AbstractC4881d;
import p436y3.C12066A;

/* renamed from: androidx.mediarouter.app.z */
/* loaded from: classes3.dex */
public final class C6276z extends AbstractC0797z {

    /* renamed from: c */
    public final ArrayList f25250c = new ArrayList();

    /* renamed from: d */
    public final LayoutInflater f25251d;

    /* renamed from: e */
    public final Drawable f25252e;

    /* renamed from: f */
    public final Drawable f25253f;

    /* renamed from: g */
    public final Drawable f25254g;

    /* renamed from: h */
    public final Drawable f25255h;

    /* renamed from: i */
    public final /* synthetic */ DialogC6234A f25256i;

    public C6276z(DialogC6234A dialogC6234A) {
        this.f25256i = dialogC6234A;
        this.f25251d = LayoutInflater.from(dialogC6234A.f24974t);
        Context context = dialogC6234A.f24974t;
        this.f25252e = AbstractC4881d.m8068B(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f25253f = AbstractC4881d.m8068B(context, R.attr.mediaRouteTvIconDrawable);
        this.f25254g = AbstractC4881d.m8068B(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.f25255h = AbstractC4881d.m8068B(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        m10686f();
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: a */
    public final int mo1827a() {
        return this.f25250c.size();
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: b */
    public final int mo1828b(int i8) {
        return ((C6273w) this.f25250c.get(i8)).f25242b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        if (r2 != null) goto L25;
     */
    @Override // p038E3.AbstractC0797z
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo1829c(AbstractC0762X abstractC0762X, int i8) {
        Drawable createFromStream;
        int mo1828b = mo1828b(i8);
        C6273w c6273w = (C6273w) this.f25250c.get(i8);
        if (mo1828b == 1) {
            ((C6272v) abstractC0762X).f25240t.setText(c6273w.f25241a.toString());
            return;
        }
        if (mo1828b != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        C6275y c6275y = (C6275y) abstractC0762X;
        C12066A c12066a = (C12066A) c6273w.f25241a;
        View view = c6275y.f25245t;
        view.setVisibility(0);
        c6275y.f25247v.setVisibility(4);
        view.setOnClickListener(new ViewOnClickListenerC6274x(c6275y, c12066a));
        c6275y.f25248w.setText(c12066a.f50910d);
        C6276z c6276z = c6275y.f25249x;
        c6276z.getClass();
        Uri uri = c12066a.f50912f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(c6276z.f25256i.f24974t.getContentResolver().openInputStream(uri), null);
            } catch (IOException e3) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e3);
            }
        }
        int i9 = c12066a.f50919m;
        createFromStream = i9 != 1 ? i9 != 2 ? c12066a.m19228e() ? c6276z.f25255h : c6276z.f25252e : c6276z.f25254g : c6276z.f25253f;
        c6275y.f25246u.setImageDrawable(createFromStream);
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: d */
    public final AbstractC0762X mo1830d(ViewGroup viewGroup, int i8) {
        LayoutInflater layoutInflater = this.f25251d;
        if (i8 != 1) {
            if (i8 == 2) {
                return new C6275y(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            throw new IllegalStateException();
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        C6272v c6272v = new C6272v(inflate);
        c6272v.f25240t = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return c6272v;
    }

    /* renamed from: f */
    public final void m10686f() {
        ArrayList arrayList = this.f25250c;
        arrayList.clear();
        DialogC6234A dialogC6234A = this.f25256i;
        arrayList.add(new C6273w(dialogC6234A.f24974t.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = dialogC6234A.f24976v;
        int size = arrayList2.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList2.get(i8);
            i8++;
            arrayList.add(new C6273w((C12066A) obj));
        }
        this.f2858a.m1603a();
    }
}
