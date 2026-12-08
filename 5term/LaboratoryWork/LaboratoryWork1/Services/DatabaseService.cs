using SQLite;
using LaboratoryWork1.Model;

namespace LaboratoryWork1.Services;

public class DatabaseService
{
    private readonly SQLiteConnection _db;

    public DatabaseService()
    {
        string folder = Path.Combine(FileSystem.AppDataDirectory, "data");
        Directory.CreateDirectory(folder);

        _db = new SQLiteConnection(Path.Combine(folder, "notes.db3"));
        _db.CreateTable<Note>();
    }

    public List<Note> GetAll() =>
        _db.Table<Note>().OrderBy(n => n.DateTimeOfNote).ToList();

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
