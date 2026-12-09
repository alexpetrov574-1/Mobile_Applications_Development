using SQLite;
using LaboratoryWork1.Model;

namespace LaboratoryWork1.Services;

/// <summary>
/// Сервисный класс для работы с БД SQLite.
/// </summary>
public class DatabaseService
{
    /// <summary>
    /// Поле подключения к БД SQLite.
    /// </summary>
    private readonly SQLiteConnection _db;

    /// <summary>
    /// Конструктор сервисного класса.
    /// </summary>
    public DatabaseService()
    {
        string folder = Path.Combine(FileSystem.AppDataDirectory, "data");
        Directory.CreateDirectory(folder);

        _db = new SQLiteConnection(Path.Combine(folder, "notes.db3"));
        _db.CreateTable<Note>();
    }

    /// <summary>
    /// Метод отображения списка из БД.
    /// </summary>
    /// <returns>Список заметок.</returns>
    public List<Note> GetAll() =>
        _db.Table<Note>().OrderBy(n => n.DateTimeOfNote).ToList();

    /// <summary>
    /// Метод сохранения сущности в БД.
    /// </summary>
    /// <param name="note">Заметка.</param>
    /// <returns>Или новая заметка или обновленная заметка.</returns>
    public int Save(Note note)
    {
        note.DateTimeOfUpdated = DateTime.Now;

        if (note.Id == 0)
        {
            note.DateTimeOfCreated = note.DateTimeOfUpdated;
            return _db.Insert(note);
        }

        return _db.Update(note);
    }
}
