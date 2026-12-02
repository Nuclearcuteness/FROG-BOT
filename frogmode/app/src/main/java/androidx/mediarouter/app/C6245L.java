package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.frogmode.skeleton.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p038E3.AbstractC0762X;
import p038E3.AbstractC0797z;
import p181V1.AbstractC4881d;
import p419w3.C11728C;
import p436y3.AbstractC12101m;
import p436y3.C12066A;
import p436y3.C12068C;
import p436y3.C12100l;
import p436y3.C12114z;

/* renamed from: androidx.mediarouter.app.L */
/* loaded from: classes3.dex */
public final class C6245L extends AbstractC0797z {

    /* renamed from: c */
    public final ArrayList f25018c = new ArrayList();

    /* renamed from: d */
    public final LayoutInflater f25019d;

    /* renamed from: e */
    public final Drawable f25020e;

    /* renamed from: f */
    public final Drawable f25021f;

    /* renamed from: g */
    public final Drawable f25022g;

    /* renamed from: h */
    public final Drawable f25023h;

    /* renamed from: i */
    public C6243J f25024i;

    /* renamed from: j */
    public final int f25025j;

    /* renamed from: k */
    public final AccelerateDecelerateInterpolator f25026k;

    /* renamed from: l */
    public final /* synthetic */ DialogC6247N f25027l;

    public C6245L(DialogC6247N dialogC6247N) {
        this.f25027l = dialogC6247N;
        this.f25019d = LayoutInflater.from(dialogC6247N.f25080z);
        Context context = dialogC6247N.f25080z;
        this.f25020e = AbstractC4881d.m8068B(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f25021f = AbstractC4881d.m8068B(context, R.attr.mediaRouteTvIconDrawable);
        this.f25022g = AbstractC4881d.m8068B(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.f25023h = AbstractC4881d.m8068B(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.f25025j = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.f25026k = new AccelerateDecelerateInterpolator();
        m10633i();
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: a */
    public final int mo1827a() {
        return this.f25018c.size() + 1;
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: b */
    public final int mo1828b(int i8) {
        C6243J c6243j;
        if (i8 == 0) {
            c6243j = this.f25024i;
        } else {
            c6243j = (C6243J) this.f25018c.get(i8 - 1);
        }
        return c6243j.f25007b;
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: c */
    public final void mo1829c(AbstractC0762X abstractC0762X, int i8) {
        C11728C m19225b;
        C12100l c12100l;
        ArrayList arrayList = this.f25018c;
        int i9 = (i8 == 0 ? this.f25024i : (C6243J) arrayList.get(i8 - 1)).f25007b;
        boolean z8 = true;
        C6243J c6243j = i8 == 0 ? this.f25024i : (C6243J) arrayList.get(i8 - 1);
        DialogC6247N dialogC6247N = this.f25027l;
        int i10 = 0;
        if (i9 == 1) {
            dialogC6247N.f25048H.put(((C12066A) c6243j.f25006a).f50909c, (AbstractC6238E) abstractC0762X);
            C6241H c6241h = (C6241H) abstractC0762X;
            DialogC6247N dialogC6247N2 = c6241h.f25004z.f25027l;
            if (dialogC6247N2.f25071e0 && Collections.unmodifiableList(dialogC6247N2.f25075u.f50927u).size() > 1) {
                i10 = c6241h.f25003y;
            }
            View view = c6241h.f2660a;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i10;
            view.setLayoutParams(layoutParams);
            C12066A c12066a = (C12066A) c6243j.f25006a;
            c6241h.m10616p(c12066a);
            c6241h.f25002x.setText(c12066a.f50910d);
            return;
        }
        if (i9 == 2) {
            ((C6242I) abstractC0762X).f25005t.setText(c6243j.f25006a.toString());
            return;
        }
        float f8 = 1.0f;
        if (i9 != 3) {
            if (i9 != 4) {
                throw new IllegalStateException();
            }
            C6240G c6240g = (C6240G) abstractC0762X;
            C12066A c12066a2 = (C12066A) c6243j.f25006a;
            c6240g.f25000y = c12066a2;
            ImageView imageView = c6240g.f24996u;
            imageView.setVisibility(0);
            c6240g.f24997v.setVisibility(4);
            C6245L c6245l = c6240g.f25001z;
            List unmodifiableList = Collections.unmodifiableList(c6245l.f25027l.f25075u.f50927u);
            if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == c12066a2) {
                f8 = c6240g.f24999x;
            }
            View view2 = c6240g.f24995t;
            view2.setAlpha(f8);
            view2.setOnClickListener(new ViewOnClickListenerC6237D(3, c6240g));
            imageView.setImageDrawable(c6245l.m10631g(c12066a2));
            c6240g.f24998w.setText(c12066a2.f50910d);
            return;
        }
        dialogC6247N.f25048H.put(((C12066A) c6243j.f25006a).f50909c, (AbstractC6238E) abstractC0762X);
        C6244K c6244k = (C6244K) abstractC0762X;
        C12066A c12066a3 = (C12066A) c6243j.f25006a;
        C6245L c6245l2 = c6244k.f25014G;
        DialogC6247N dialogC6247N3 = c6245l2.f25027l;
        if (c12066a3 == dialogC6247N3.f25075u && Collections.unmodifiableList(c12066a3.f50927u).size() > 0) {
            Iterator it = Collections.unmodifiableList(c12066a3.f50927u).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C12066A c12066a4 = (C12066A) it.next();
                if (!dialogC6247N3.f25077w.contains(c12066a4)) {
                    c12066a3 = c12066a4;
                    break;
                }
            }
        }
        c6244k.m10616p(c12066a3);
        Drawable m10631g = c6245l2.m10631g(c12066a3);
        ImageView imageView2 = c6244k.f25016y;
        imageView2.setImageDrawable(m10631g);
        c6244k.f25008A.setText(c12066a3.f50910d);
        CheckBox checkBox = c6244k.f25010C;
        checkBox.setVisibility(0);
        boolean m10628r = c6244k.m10628r(c12066a3);
        boolean z9 = !dialogC6247N3.f25079y.contains(c12066a3) && (!c6244k.m10628r(c12066a3) || Collections.unmodifiableList(dialogC6247N3.f25075u.f50927u).size() >= 2) && (!c6244k.m10628r(c12066a3) || ((m19225b = dialogC6247N3.f25075u.m19225b(c12066a3)) != null && ((c12100l = (C12100l) m19225b.f49597n) == null || c12100l.f51043c)));
        checkBox.setChecked(m10628r);
        c6244k.f25017z.setVisibility(4);
        imageView2.setVisibility(0);
        View view3 = c6244k.f25015x;
        view3.setEnabled(z9);
        checkBox.setEnabled(z9);
        c6244k.f24990u.setEnabled(z9 || m10628r);
        if (!z9 && !m10628r) {
            z8 = false;
        }
        c6244k.f24991v.setEnabled(z8);
        ViewOnClickListenerC6237D viewOnClickListenerC6237D = c6244k.f25013F;
        view3.setOnClickListener(viewOnClickListenerC6237D);
        checkBox.setOnClickListener(viewOnClickListenerC6237D);
        if (m10628r && !c6244k.f24989t.m19228e()) {
            i10 = c6244k.f25012E;
        }
        RelativeLayout relativeLayout = c6244k.f25009B;
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i10;
        relativeLayout.setLayoutParams(layoutParams2);
        float f9 = c6244k.f25011D;
        view3.setAlpha((z9 || m10628r) ? 1.0f : f9);
        if (!z9 && m10628r) {
            f8 = f9;
        }
        checkBox.setAlpha(f8);
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: d */
    public final AbstractC0762X mo1830d(ViewGroup viewGroup, int i8) {
        LayoutInflater layoutInflater = this.f25019d;
        if (i8 == 1) {
            return new C6241H(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i8 == 2) {
            return new C6242I(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i8 == 3) {
            return new C6244K(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i8 == 4) {
            return new C6240G(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        throw new IllegalStateException();
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: e */
    public final void mo1831e(AbstractC0762X abstractC0762X) {
        this.f25027l.f25048H.values().remove(abstractC0762X);
    }

    /* renamed from: f */
    public final void m10630f(View view, int i8) {
        C6261k c6261k = new C6261k(i8, view.getLayoutParams().height, view, 1);
        c6261k.setAnimationListener(new AnimationAnimationListenerC6263m(2, this));
        c6261k.setDuration(this.f25025j);
        c6261k.setInterpolator(this.f25026k);
        view.startAnimation(c6261k);
    }

    /* renamed from: g */
    public final Drawable m10631g(C12066A c12066a) {
        Uri uri = c12066a.f50912f;
        if (uri != null) {
            try {
                Drawable createFromStream = Drawable.createFromStream(this.f25027l.f25080z.getContentResolver().openInputStream(uri), null);
                if (createFromStream != null) {
                    return createFromStream;
                }
            } catch (IOException e3) {
                Log.w("MediaRouteCtrlDialog", "Failed to load " + uri, e3);
            }
        }
        int i8 = c12066a.f50919m;
        return i8 != 1 ? i8 != 2 ? c12066a.m19228e() ? this.f25023h : this.f25020e : this.f25022g : this.f25021f;
    }

    /* renamed from: h */
    public final void m10632h() {
        C12100l c12100l;
        DialogC6247N dialogC6247N = this.f25027l;
        ArrayList arrayList = dialogC6247N.f25079y;
        arrayList.clear();
        ArrayList arrayList2 = dialogC6247N.f25077w;
        ArrayList arrayList3 = new ArrayList();
        C12114z c12114z = dialogC6247N.f25075u.f50907a;
        c12114z.getClass();
        C12068C.m19243b();
        for (C12066A c12066a : Collections.unmodifiableList(c12114z.f51117b)) {
            C11728C m19225b = dialogC6247N.f25075u.m19225b(c12066a);
            if (m19225b != null && (c12100l = (C12100l) m19225b.f49597n) != null && c12100l.f51044d) {
                arrayList3.add(c12066a);
            }
        }
        HashSet hashSet = new HashSet(arrayList2);
        hashSet.removeAll(arrayList3);
        arrayList.addAll(hashSet);
        this.f2858a.m1603a();
    }

    /* renamed from: i */
    public final void m10633i() {
        ArrayList arrayList = this.f25018c;
        arrayList.clear();
        DialogC6247N dialogC6247N = this.f25027l;
        this.f25024i = new C6243J(1, dialogC6247N.f25075u);
        ArrayList arrayList2 = dialogC6247N.f25076v;
        boolean z8 = false;
        if (arrayList2.isEmpty()) {
            arrayList.add(new C6243J(3, dialogC6247N.f25075u));
        } else {
            int size = arrayList2.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList2.get(i8);
                i8++;
                arrayList.add(new C6243J(3, (C12066A) obj));
            }
        }
        ArrayList arrayList3 = dialogC6247N.f25077w;
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z9 = false;
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList3.get(i9);
                i9++;
                C12066A c12066a = (C12066A) obj2;
                if (!arrayList2.contains(c12066a)) {
                    if (!z9) {
                        dialogC6247N.f25075u.getClass();
                        AbstractC12101m m19224a = C12066A.m19224a();
                        String mo19271j = m19224a != null ? m19224a.mo19271j() : null;
                        if (TextUtils.isEmpty(mo19271j)) {
                            mo19271j = dialogC6247N.f25080z.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new C6243J(2, mo19271j));
                        z9 = true;
                    }
                    arrayList.add(new C6243J(3, c12066a));
                }
            }
        }
        ArrayList arrayList4 = dialogC6247N.f25078x;
        if (!arrayList4.isEmpty()) {
            int size3 = arrayList4.size();
            int i10 = 0;
            while (i10 < size3) {
                Object obj3 = arrayList4.get(i10);
                i10++;
                C12066A c12066a2 = (C12066A) obj3;
                C12066A c12066a3 = dialogC6247N.f25075u;
                if (c12066a3 != c12066a2) {
                    if (!z8) {
                        c12066a3.getClass();
                        AbstractC12101m m19224a2 = C12066A.m19224a();
                        String mo19272k = m19224a2 != null ? m19224a2.mo19272k() : null;
                        if (TextUtils.isEmpty(mo19272k)) {
                            mo19272k = dialogC6247N.f25080z.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new C6243J(2, mo19272k));
                        z8 = true;
                    }
                    arrayList.add(new C6243J(4, c12066a2));
                }
            }
        }
        m10632h();
    }
}
