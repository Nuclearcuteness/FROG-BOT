package p303j;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.frogmode.skeleton.R;
import java.util.WeakHashMap;
import p040E5.RunnableC0870F;
import p358p.C10484v0;
import p394t1.AbstractC10907C;
import p394t1.AbstractC10914J;

/* renamed from: j.h */
/* loaded from: classes3.dex */
public class DialogInterfaceC8864h extends AbstractDialogC8879w implements DialogInterface {

    /* renamed from: r */
    public final C8862f f37069r;

    public DialogInterfaceC8864h(ContextThemeWrapper contextThemeWrapper, int i8) {
        super(contextThemeWrapper, m14700i(contextThemeWrapper, i8));
        this.f37069r = new C8862f(getContext(), this, getWindow());
    }

    /* renamed from: i */
    public static int m14700i(Context context, int i8) {
        if (((i8 >>> 24) & 255) >= 1) {
            return i8;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // p303j.AbstractDialogC8879w, p251d.DialogC6804n, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i8;
        ListAdapter listAdapter;
        View findViewById;
        super.onCreate(bundle);
        C8862f c8862f = this.f37069r;
        c8862f.f37042b.setContentView(c8862f.f37065y);
        Window window = c8862f.f37043c;
        View findViewById2 = window.findViewById(R.id.parentPanel);
        View findViewById3 = findViewById2.findViewById(R.id.topPanel);
        View findViewById4 = findViewById2.findViewById(R.id.contentPanel);
        View findViewById5 = findViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById2.findViewById(R.id.customPanel);
        View view = c8862f.f37046f;
        if (view == null) {
            view = null;
        }
        boolean z8 = view != null;
        if (!z8 || !C8862f.m14696a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z8) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (c8862f.f37047g) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (c8862f.f37045e != null) {
                ((LinearLayout.LayoutParams) ((C10484v0) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View findViewById6 = viewGroup.findViewById(R.id.topPanel);
        View findViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View findViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup m14698c = C8862f.m14698c(findViewById6, findViewById3);
        ViewGroup m14698c2 = C8862f.m14698c(findViewById7, findViewById4);
        ViewGroup m14698c3 = C8862f.m14698c(findViewById8, findViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        c8862f.f37057q = nestedScrollView;
        nestedScrollView.setFocusable(false);
        c8862f.f37057q.setNestedScrollingEnabled(false);
        TextView textView = (TextView) m14698c2.findViewById(android.R.id.message);
        c8862f.f37061u = textView;
        if (textView != null) {
            textView.setVisibility(8);
            c8862f.f37057q.removeView(c8862f.f37061u);
            if (c8862f.f37045e != null) {
                ViewGroup viewGroup2 = (ViewGroup) c8862f.f37057q.getParent();
                int indexOfChild = viewGroup2.indexOfChild(c8862f.f37057q);
                viewGroup2.removeViewAt(indexOfChild);
                viewGroup2.addView(c8862f.f37045e, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                m14698c2.setVisibility(8);
            }
        }
        Button button = (Button) m14698c3.findViewById(android.R.id.button1);
        c8862f.f37048h = button;
        ViewOnClickListenerC8857a viewOnClickListenerC8857a = c8862f.f37040E;
        button.setOnClickListener(viewOnClickListenerC8857a);
        if (TextUtils.isEmpty(c8862f.f37049i)) {
            c8862f.f37048h.setVisibility(8);
            i8 = 0;
        } else {
            c8862f.f37048h.setText(c8862f.f37049i);
            c8862f.f37048h.setVisibility(0);
            i8 = 1;
        }
        Button button2 = (Button) m14698c3.findViewById(android.R.id.button2);
        c8862f.f37051k = button2;
        button2.setOnClickListener(viewOnClickListenerC8857a);
        if (TextUtils.isEmpty(c8862f.f37052l)) {
            c8862f.f37051k.setVisibility(8);
        } else {
            c8862f.f37051k.setText(c8862f.f37052l);
            c8862f.f37051k.setVisibility(0);
            i8 |= 2;
        }
        Button button3 = (Button) m14698c3.findViewById(android.R.id.button3);
        c8862f.f37054n = button3;
        button3.setOnClickListener(viewOnClickListenerC8857a);
        if (TextUtils.isEmpty(c8862f.f37055o)) {
            c8862f.f37054n.setVisibility(8);
        } else {
            c8862f.f37054n.setText(c8862f.f37055o);
            c8862f.f37054n.setVisibility(0);
            i8 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        c8862f.f37041a.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i8 == 1) {
                Button button4 = c8862f.f37048h;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (i8 == 2) {
                Button button5 = c8862f.f37051k;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i8 == 4) {
                Button button6 = c8862f.f37054n;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i8 == 0) {
            m14698c3.setVisibility(8);
        }
        if (c8862f.f37062v != null) {
            m14698c.addView(c8862f.f37062v, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            c8862f.f37059s = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(c8862f.f37044d) || !c8862f.f37038C) {
                window.findViewById(R.id.title_template).setVisibility(8);
                c8862f.f37059s.setVisibility(8);
                m14698c.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                c8862f.f37060t = textView2;
                textView2.setText(c8862f.f37044d);
                Drawable drawable = c8862f.f37058r;
                if (drawable != null) {
                    c8862f.f37059s.setImageDrawable(drawable);
                } else {
                    c8862f.f37060t.setPadding(c8862f.f37059s.getPaddingLeft(), c8862f.f37059s.getPaddingTop(), c8862f.f37059s.getPaddingRight(), c8862f.f37059s.getPaddingBottom());
                    c8862f.f37059s.setVisibility(8);
                }
            }
        }
        boolean z9 = viewGroup.getVisibility() != 8;
        int i9 = (m14698c == null || m14698c.getVisibility() == 8) ? 0 : 1;
        boolean z10 = m14698c3.getVisibility() != 8;
        if (!z10 && (findViewById = m14698c2.findViewById(R.id.textSpacerNoButtons)) != null) {
            findViewById.setVisibility(0);
        }
        if (i9 != 0) {
            NestedScrollView nestedScrollView2 = c8862f.f37057q;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View findViewById9 = c8862f.f37045e != null ? m14698c.findViewById(R.id.titleDividerNoCustom) : null;
            if (findViewById9 != null) {
                findViewById9.setVisibility(0);
            }
        } else {
            View findViewById10 = m14698c2.findViewById(R.id.textSpacerNoTitle);
            if (findViewById10 != null) {
                findViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = c8862f.f37045e;
        if (alertController$RecycleListView != null) {
            alertController$RecycleListView.getClass();
            if (!z10 || i9 == 0) {
                alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i9 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f24124m, alertController$RecycleListView.getPaddingRight(), z10 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f24125n);
            }
        }
        if (!z9) {
            View view2 = c8862f.f37045e;
            if (view2 == null) {
                view2 = c8862f.f37057q;
            }
            if (view2 != null) {
                int i10 = i9 | (z10 ? 2 : 0);
                View findViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View findViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 23) {
                    WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                    if (i11 >= 23) {
                        AbstractC10907C.m17748b(view2, i10, 3);
                    }
                    if (findViewById11 != null) {
                        m14698c2.removeView(findViewById11);
                    }
                    if (findViewById12 != null) {
                        m14698c2.removeView(findViewById12);
                    }
                } else {
                    if (findViewById11 != null && (i10 & 1) == 0) {
                        m14698c2.removeView(findViewById11);
                        findViewById11 = null;
                    }
                    if (findViewById12 != null && (i10 & 2) == 0) {
                        m14698c2.removeView(findViewById12);
                        findViewById12 = null;
                    }
                    if (findViewById11 != null || findViewById12 != null) {
                        AlertController$RecycleListView alertController$RecycleListView2 = c8862f.f37045e;
                        if (alertController$RecycleListView2 != null) {
                            alertController$RecycleListView2.setOnScrollListener(new C8858b(findViewById11, findViewById12));
                            c8862f.f37045e.post(new RunnableC0870F(c8862f, findViewById11, findViewById12));
                        } else {
                            if (findViewById11 != null) {
                                m14698c2.removeView(findViewById11);
                            }
                            if (findViewById12 != null) {
                                m14698c2.removeView(findViewById12);
                            }
                        }
                    }
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView3 = c8862f.f37045e;
        if (alertController$RecycleListView3 == null || (listAdapter = c8862f.f37063w) == null) {
            return;
        }
        alertController$RecycleListView3.setAdapter(listAdapter);
        int i12 = c8862f.f37064x;
        if (i12 > -1) {
            alertController$RecycleListView3.setItemChecked(i12, true);
            alertController$RecycleListView3.setSelection(i12);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f37069r.f37057q;
        if (nestedScrollView == null || !nestedScrollView.m10296g(keyEvent)) {
            return super.onKeyDown(i8, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i8, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f37069r.f37057q;
        if (nestedScrollView == null || !nestedScrollView.m10296g(keyEvent)) {
            return super.onKeyUp(i8, keyEvent);
        }
        return true;
    }

    @Override // p303j.AbstractDialogC8879w, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C8862f c8862f = this.f37069r;
        c8862f.f37044d = charSequence;
        TextView textView = c8862f.f37060t;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
