package androidx.mediarouter.app;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import p181V1.AbstractC4881d;
import p241b7.AbstractC6437i;
import p248c5.AbstractC6537b;
import p316k1.AbstractC8970b;
import p419w3.C11728C;
import p436y3.C12066A;
import p436y3.C12100l;

/* renamed from: androidx.mediarouter.app.K */
/* loaded from: classes3.dex */
public final class C6244K extends AbstractC6238E {

    /* renamed from: A */
    public final TextView f25008A;

    /* renamed from: B */
    public final RelativeLayout f25009B;

    /* renamed from: C */
    public final CheckBox f25010C;

    /* renamed from: D */
    public final float f25011D;

    /* renamed from: E */
    public final int f25012E;

    /* renamed from: F */
    public final ViewOnClickListenerC6237D f25013F;

    /* renamed from: G */
    public final /* synthetic */ C6245L f25014G;

    /* renamed from: x */
    public final View f25015x;

    /* renamed from: y */
    public final ImageView f25016y;

    /* renamed from: z */
    public final ProgressBar f25017z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6244K(C6245L c6245l, View view) {
        super(c6245l.f25027l, view, (ImageButton) view.findViewById(R.id.mr_cast_mute_button), (MediaRouteVolumeSlider) view.findViewById(R.id.mr_cast_volume_slider));
        this.f25014G = c6245l;
        this.f25013F = new ViewOnClickListenerC6237D(4, this);
        this.f25015x = view;
        this.f25016y = (ImageView) view.findViewById(R.id.mr_cast_route_icon);
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_cast_route_progress_bar);
        this.f25017z = progressBar;
        this.f25008A = (TextView) view.findViewById(R.id.mr_cast_route_name);
        this.f25009B = (RelativeLayout) view.findViewById(R.id.mr_cast_volume_layout);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.mr_cast_checkbox);
        this.f25010C = checkBox;
        DialogC6247N dialogC6247N = c6245l.f25027l;
        Context context = dialogC6247N.f25080z;
        Drawable m11028R = AbstractC6437i.m11028R(AbstractC6537b.m11485D(context, R.drawable.mr_cast_checkbox));
        if (AbstractC4881d.m8079M(context)) {
            m11028R.setTint(AbstractC8970b.m15037v(context, R.color.mr_dynamic_dialog_icon_light));
        }
        checkBox.setButtonDrawable(m11028R);
        AbstractC4881d.m8090X(dialogC6247N.f25080z, progressBar);
        this.f25011D = AbstractC4881d.m8119y(dialogC6247N.f25080z);
        Resources resources = dialogC6247N.f25080z.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        TypedValue typedValue = new TypedValue();
        resources.getValue(R.dimen.mr_dynamic_dialog_row_height, typedValue, true);
        this.f25012E = (int) typedValue.getDimension(displayMetrics);
    }

    /* renamed from: r */
    public final boolean m10628r(C12066A c12066a) {
        if (c12066a.m19230g()) {
            return true;
        }
        C11728C m19225b = this.f25014G.f25027l.f25075u.m19225b(c12066a);
        if (m19225b == null) {
            return false;
        }
        C12100l c12100l = (C12100l) m19225b.f49597n;
        return (c12100l != null ? c12100l.f51042b : 1) == 3;
    }

    /* renamed from: s */
    public final void m10629s(boolean z8, boolean z9) {
        CheckBox checkBox = this.f25010C;
        checkBox.setEnabled(false);
        this.f25015x.setEnabled(false);
        checkBox.setChecked(z8);
        if (z8) {
            this.f25016y.setVisibility(4);
            this.f25017z.setVisibility(0);
        }
        if (z9) {
            this.f25014G.m10630f(this.f25009B, z8 ? this.f25012E : 0);
        }
    }
}
