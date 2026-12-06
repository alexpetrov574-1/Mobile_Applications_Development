using LaboratoryWork1.Services;
using LaboratoryWork1.Model;

namespace LaboratoryWork1
{
    public partial class MainPage : ContentPage
    {
        private readonly NotesService _service;

        public MainPage(NotesService service)
        {
            InitializeComponent();
            _service = service;

            // подписки на события в коде, как рекомендует методичка
            SearchBox.TextChanged += (s, e) => Refresh();
            NotesList.SelectionChanged += (s, e) => EditButton.IsEnabled = NotesList.SelectedItem != null;
            AddButton.Clicked += OnAddClicked;
            EditButton.Clicked += OnEditClicked;
        }

        /// <summary>
        /// Обновляем список при возврате со страницы заметки.
        /// </summary>
        protected override void OnAppearing()
        {
            base.OnAppearing();
            NotesList.SelectedItem = null;
            Refresh();
        }

        private void Refresh() => NotesList.ItemsSource = _service.Search(SearchBox.Text).ToList();

        private async void OnAddClicked(object? sender, EventArgs e)
            => await Shell.Current.GoToAsync(nameof(FormEditNotePage));

        private async void OnEditClicked(object? sender, EventArgs e)
        {
            if (NotesList.SelectedItem is not Note note) return;
            else
            {
                await Shell.Current.GoToAsync(nameof(FormEditNotePage),
                new Dictionary<string, object> { ["Note"] = note });
            }
        }

        public MainPage()
        {
            InitializeComponent();
        }

    }
}
