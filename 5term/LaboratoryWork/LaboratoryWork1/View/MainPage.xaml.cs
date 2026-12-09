using LaboratoryWork1.Services;
using LaboratoryWork1.Model;

namespace LaboratoryWork1;

/// <summary>
/// Класс главного окна.
/// </summary>
public partial class MainPage : ContentPage
{
    /// <summary>
    /// Сервис заметки.
    /// </summary>
    private readonly NotesService _service;

    /// <summary>
    /// Конструктор главной страницы.
    /// </summary>
    /// <param name="service">Сервис заметки.</param>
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

    /// <summary>
    /// Метод обновления в UI.
    /// </summary>
    private void Refresh() => NotesList.ItemsSource = _service.Search(SearchBox.Text).ToList();

    /// <summary>
    /// Обработчик события для нажатия кнопки добавления заметки.
    /// </summary>
    private async void OnAddClicked(object? sender, EventArgs e)
        => await Shell.Current.GoToAsync(nameof(FormEditNotePage));

    /// <summary>
    /// Обработчик события для нажатия кнопки редактирования заметки.
    /// </summary>
    private async void OnEditClicked(object? sender, EventArgs e)
    {
        if (NotesList.SelectedItem is not Note note) return;
        else
        {
            await Shell.Current.GoToAsync(nameof(FormEditNotePage),
            new Dictionary<string, object> { ["Note"] = note });
        }
    }
}
