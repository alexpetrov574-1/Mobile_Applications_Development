using LaboratoryWork1.Model;

namespace LaboratoryWork1.Services;

/// <summary>
/// Сервисный класс для работы заметками.
/// </summary>
public class NotesService
{
    /// <summary>
    /// Поле с БД заметок.
    /// </summary>
    private readonly DatabaseService _db;

    /// <summary>
    /// Конструктор класса.
    /// </summary>
    /// <param name="db">БД.</param>
    public NotesService(DatabaseService db) => _db = db;

    /// <summary>
    /// Метод сохранения списка заметок.
    /// </summary>
    /// <param name="note">Заметка для сохранения.</param>
    public void Save(Note note) => _db.Save(note);

    /// <summary>
    /// Метод поиска заметки.
    /// </summary>
    /// <param name="q">Заметок.</param>
    /// <returns>Заметка.</returns>
    public IEnumerable<Note> Search(string q)
    {
        List<Note> notes = _db.GetAll();

        return string.IsNullOrWhiteSpace(q)
            ? notes
            : notes.Where(n => n.NameOfNote.Contains(q, StringComparison.OrdinalIgnoreCase)
            || n.BodyOfNote.Contains(q, StringComparison.OrdinalIgnoreCase));
    }
}
