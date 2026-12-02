package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import p294i.AbstractC7721a;
import p335m2.C10127h;
import p349o.C10319o;
import p349o.InterfaceC10330z;
import p349o.MenuC10317m;

/* loaded from: classes3.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC10330z, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: A */
    public final boolean f24139A;

    /* renamed from: B */
    public LayoutInflater f24140B;

    /* renamed from: C */
    public boolean f24141C;

    /* renamed from: m */
    public C10319o f24142m;

    /* renamed from: n */
    public ImageView f24143n;

    /* renamed from: o */
    public RadioButton f24144o;

    /* renamed from: p */
    public TextView f24145p;

    /* renamed from: q */
    public CheckBox f24146q;

    /* renamed from: r */
    public TextView f24147r;

    /* renamed from: s */
    public ImageView f24148s;

    /* renamed from: t */
    public ImageView f24149t;

    /* renamed from: u */
    public LinearLayout f24150u;

    /* renamed from: v */
    public final Drawable f24151v;

    /* renamed from: w */
    public final int f24152w;

    /* renamed from: x */
    public final Context f24153x;

    /* renamed from: y */
    public boolean f24154y;

    /* renamed from: z */
    public final Drawable f24155z;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C10127h m16219C = C10127h.m16219C(getContext(), attributeSet, AbstractC7721a.f31584r, R.attr.listMenuViewStyle);
        this.f24151v = m16219C.m16244w(5);
        TypedArray typedArray = (TypedArray) m16219C.f43375o;
        this.f24152w = typedArray.getResourceId(1, -1);
        this.f24154y = typedArray.getBoolean(7, false);
        this.f24153x = context;
        this.f24155z = m16219C.m16244w(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f24139A = obtainStyledAttributes.hasValue(0);
        m16219C.m16223D();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f24140B == null) {
            this.f24140B = LayoutInflater.from(getContext());
        }
        return this.f24140B;
    }

    private void setSubMenuArrowVisible(boolean z8) {
        ImageView imageView = this.f24148s;
        if (imageView != null) {
            imageView.setVisibility(z8 ? 0 : 8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        if (r0 == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0127  */
    @Override // p349o.InterfaceC10330z
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo10112a(C10319o c10319o) {
        boolean z8;
        String sb;
        this.f24142m = c10319o;
        int i8 = 0;
        setVisibility(c10319o.isVisible() ? 0 : 8);
        setTitle(c10319o.f44082e);
        setCheckable(c10319o.isCheckable());
        if (c10319o.f44091n.mo16480o()) {
            if ((c10319o.f44091n.mo16479n() ? c10319o.f44087j : c10319o.f44085h) != 0) {
                z8 = true;
                c10319o.f44091n.mo16479n();
                if (z8) {
                    C10319o c10319o2 = this.f24142m;
                    if (c10319o2.f44091n.mo16480o()) {
                        boolean z9 = (c10319o2.f44091n.mo16479n() ? c10319o2.f44087j : c10319o2.f44085h) != 0;
                    }
                }
                i8 = 8;
                if (i8 == 0) {
                    TextView textView = this.f24147r;
                    C10319o c10319o3 = this.f24142m;
                    char c6 = c10319o3.f44091n.mo16479n() ? c10319o3.f44087j : c10319o3.f44085h;
                    if (c6 == 0) {
                        sb = "";
                    } else {
                        MenuC10317m menuC10317m = c10319o3.f44091n;
                        Resources resources = menuC10317m.f44048a.getResources();
                        StringBuilder sb2 = new StringBuilder();
                        if (ViewConfiguration.get(menuC10317m.f44048a).hasPermanentMenuKey()) {
                            sb2.append(resources.getString(R.string.abc_prepend_shortcut_label));
                        }
                        int i9 = menuC10317m.mo16479n() ? c10319o3.f44088k : c10319o3.f44086i;
                        C10319o.m16512c(sb2, i9, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                        C10319o.m16512c(sb2, i9, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                        C10319o.m16512c(sb2, i9, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                        C10319o.m16512c(sb2, i9, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                        C10319o.m16512c(sb2, i9, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                        C10319o.m16512c(sb2, i9, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                        if (c6 == '\b') {
                            sb2.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                        } else if (c6 == '\n') {
                            sb2.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                        } else if (c6 != ' ') {
                            sb2.append(c6);
                        } else {
                            sb2.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                        }
                        sb = sb2.toString();
                    }
                    textView.setText(sb);
                }
                if (this.f24147r.getVisibility() != i8) {
                    this.f24147r.setVisibility(i8);
                }
                setIcon(c10319o.getIcon());
                setEnabled(c10319o.isEnabled());
                setSubMenuArrowVisible(c10319o.hasSubMenu());
                setContentDescription(c10319o.f44094q);
            }
        }
        z8 = false;
        c10319o.f44091n.mo16479n();
        if (z8) {
        }
        i8 = 8;
        if (i8 == 0) {
        }
        if (this.f24147r.getVisibility() != i8) {
        }
        setIcon(c10319o.getIcon());
        setEnabled(c10319o.isEnabled());
        setSubMenuArrowVisible(c10319o.hasSubMenu());
        setContentDescription(c10319o.f44094q);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f24149t;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f24149t.getLayoutParams();
        rect.top = this.f24149t.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // p349o.InterfaceC10330z
    public C10319o getItemData() {
        return this.f24142m;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f24151v);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f24145p = textView;
        int i8 = this.f24152w;
        if (i8 != -1) {
            textView.setTextAppearance(this.f24153x, i8);
        }
        this.f24147r = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f24148s = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f24155z);
        }
        this.f24149t = (ImageView) findViewById(R.id.group_divider);
        this.f24150u = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i8, int i9) {
        if (this.f24143n != null && this.f24154y) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f24143n.getLayoutParams();
            int i10 = layoutParams.height;
            if (i10 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i10;
            }
        }
        super.onMeasure(i8, i9);
    }

    public void setCheckable(boolean z8) {
        CompoundButton compoundButton;
        View view;
        if (!z8 && this.f24144o == null && this.f24146q == null) {
            return;
        }
        if ((this.f24142m.f44101x & 4) != 0) {
            if (this.f24144o == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f24144o = radioButton;
                LinearLayout linearLayout = this.f24150u;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f24144o;
            view = this.f24146q;
        } else {
            if (this.f24146q == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f24146q = checkBox;
                LinearLayout linearLayout2 = this.f24150u;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f24146q;
            view = this.f24144o;
        }
        if (z8) {
            compoundButton.setChecked(this.f24142m.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f24146q;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f24144o;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z8) {
        CompoundButton compoundButton;
        if ((this.f24142m.f44101x & 4) != 0) {
            if (this.f24144o == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f24144o = radioButton;
                LinearLayout linearLayout = this.f24150u;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f24144o;
        } else {
            if (this.f24146q == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f24146q = checkBox;
                LinearLayout linearLayout2 = this.f24150u;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f24146q;
        }
        compoundButton.setChecked(z8);
    }

    public void setForceShowIcon(boolean z8) {
        this.f24141C = z8;
        this.f24154y = z8;
    }

    public void setGroupDividerEnabled(boolean z8) {
        ImageView imageView = this.f24149t;
        if (imageView != null) {
            imageView.setVisibility((this.f24139A || !z8) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f24142m.f44091n.getClass();
        boolean z8 = this.f24141C;
        if (z8 || this.f24154y) {
            ImageView imageView = this.f24143n;
            if (imageView == null && drawable == null && !this.f24154y) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f24143n = imageView2;
                LinearLayout linearLayout = this.f24150u;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f24154y) {
                this.f24143n.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f24143n;
            if (!z8) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f24143n.getVisibility() != 0) {
                this.f24143n.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f24145p.getVisibility() != 8) {
                this.f24145p.setVisibility(8);
            }
        } else {
            this.f24145p.setText(charSequence);
            if (this.f24145p.getVisibility() != 0) {
                this.f24145p.setVisibility(0);
            }
        }
    }
}
