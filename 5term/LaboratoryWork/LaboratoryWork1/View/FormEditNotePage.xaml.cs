using LaboratoryWork1.Services;
using LaboratoryWork1.Model;

namespace LaboratoryWork1;

[QueryProperty(nameof(Note), "Note")]
public partial class FormEditNotePage : ContentPage
{
    private readonly NotesService _service;
    private Note _note = new();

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

    public FormEditNotePage(NotesService service)
    {
        InitializeComponent();
        _service = service;
        Fill();
        CancelButton.Clicked += async (s, e) => await Shell.Current.GoToAsync("..");
        SaveButton.Clicked += OnSaveClicked;
    }

    private void Fill()
    {
        TitleEntry.Text = _note.NameOfNote;
        TextEditor.Text = _note.BodyOfNote;
        DatePick.Date = _note.DateTimeOfNote.Date;
        TimePick.Time = _note.DateTimeOfNote.TimeOfDay;
    }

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