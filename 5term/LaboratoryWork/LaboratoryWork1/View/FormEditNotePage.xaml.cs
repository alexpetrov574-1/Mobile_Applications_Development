using LaboratoryWork1.Services;
using LaboratoryWork1.Model;

namespace LaboratoryWork1;

/// <summary>
/// Класс страницы формы для редактирования заметки. 
/// </summary>
[QueryProperty(nameof(Note), "Note")]
public partial class FormEditNotePage : ContentPage
{
    /// <summary>
    /// Поле сервиса заметки.
    /// </summary>
    private readonly NotesService _service;

    /// <summary>
    /// Поле заметки.
    /// </summary>
    private Note _note = new();

    /// <summary>
    /// Свойство заметки.
    /// </summary>
    public Note Note
    {
        get => _note;
        set
        {
            // работаем с копией, чтобы "Отмена" не меняла оригинал
            _note = new Note { Id = value.Id, NameOfNote = value.NameOfNote, 
                BodyOfNote = value.BodyOfNote, DateTimeOfNote = value.DateTimeOfNote, 
                DateTimeOfCreated = value.DateTimeOfCreated };
            Fill();
        }
    }

    /// <summary>
    /// Конструктор класса.
    /// </summary>
    /// <param name="service">Сервис заметки.</param>
    public FormEditNotePage(NotesService service)
    {
        InitializeComponent();
        _service = service;
        Fill();
        CancelButton.Clicked += async (s, e) => await Shell.Current.GoToAsync("..");
        SaveButton.Clicked += OnSaveClicked;
    }

    /// <summary>
    /// Метод обновления в GUI.
    /// </summary>
    private void Fill()
    {
        TitleEntry.Text = _note.NameOfNote;
        TextEditor.Text = _note.BodyOfNote;
        DatePick.Date = _note.DateTimeOfNote.Date;
        TimePick.Time = _note.DateTimeOfNote.TimeOfDay;
    }

    /// <summary>
    /// Обработчик события для нажатия кнопки сохранения заметки.
    /// </summary>
    private async void OnSaveClicked(object? sender, EventArgs e)
    {
        if (string.IsNullOrWhiteSpace(TitleEntry.Text))
        {
            await DisplayAlert("Ошибка", "Введите название заметки", "OK");
            return;
        }
        _note.NameOfNote = TitleEntry.Text.Trim();
        _note.BodyOfNote = TextEditor.Text ?? "";
        _note.DateTimeOfNote = DatePick.Date + TimePick.Time;
        _service.Save(_note);
        await Shell.Current.GoToAsync("..");
    }
}