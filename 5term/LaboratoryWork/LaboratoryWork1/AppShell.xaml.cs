namespace LaboratoryWork1
{
    public partial class AppShell : Shell
    {
        public AppShell()
        {
            InitializeComponent();
            Routing.RegisterRoute(nameof(FormEditNotePage), typeof(FormEditNotePage));
        }
    }
}
