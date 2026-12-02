package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.frogmode.skeleton.R;
import p181V1.AbstractC4881d;
import p358p.C10487x;

/* loaded from: classes3.dex */
class MediaRouteExpandCollapseButton extends C10487x {

    /* renamed from: p */
    public final AnimationDrawable f25029p;

    /* renamed from: q */
    public final AnimationDrawable f25030q;

    /* renamed from: r */
    public final String f25031r;

    /* renamed from: s */
    public final String f25032s;

    /* renamed from: t */
    public boolean f25033t;

    /* renamed from: u */
    public View.OnClickListener f25034u;

    public MediaRouteExpandCollapseButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        AnimationDrawable animationDrawable = (AnimationDrawable) context.getDrawable(R.drawable.mr_group_expand);
        this.f25029p = animationDrawable;
        AnimationDrawable animationDrawable2 = (AnimationDrawable) context.getDrawable(R.drawable.mr_group_collapse);
        this.f25030q = animationDrawable2;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(AbstractC4881d.m8118x(context), PorterDuff.Mode.SRC_IN);
        animationDrawable.setColorFilter(porterDuffColorFilter);
        animationDrawable2.setColorFilter(porterDuffColorFilter);
        String string = context.getString(R.string.mr_controller_expand_group);
        this.f25031r = string;
        this.f25032s = context.getString(R.string.mr_controller_collapse_group);
        setImageDrawable(animationDrawable.getFrame(0));
        setContentDescription(string);
        super.setOnClickListener(new ViewOnClickListenerC6237D(1, this));
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.f25034u = onClickListener;
    }
}
