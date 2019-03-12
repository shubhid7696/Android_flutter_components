
public class MainActivity extends AppCompatActivity {

    ConstraintSet c1,c2;
    ConstraintLayout constraintLayout;
    Boolean isOpen = false;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        c1 = new ConstraintSet();
        c2 = new ConstraintSet();
        btn = findViewById(R.id.button);
        constraintLayout = findViewById(R.id.mai_layout);
        c1.clone(constraintLayout);
        c2.clone(this,R.layout.circuit_detail);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TransitionManager.beginDelayedTransition(constraintLayout);
                if(!isOpen){
                    c2.applyTo(constraintLayout);
                    isOpen = !isOpen;
                }
                else {
                    c1.applyTo(constraintLayout);
                    isOpen = !isOpen;
                }
            }
        });
        if(!isOpen){
            c2.applyTo(constraintLayout);
            isOpen = !isOpen;
        }
        else {
            c1.applyTo(constraintLayout);
            isOpen = !isOpen;
        }
    }
}
