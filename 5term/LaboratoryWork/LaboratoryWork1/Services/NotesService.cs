using LaboratoryWork1.Model;

namespace LaboratoryWork1.Services;

public class NotesService
{
    private readonly DatabaseService _db;

    public NotesService(DatabaseService db) => _db = db;

    public void Save(Note note) => _db.Save(note);

    public IEnumerable<Note> Search(string q)
    {
        List<Note> notes = _db.GetAll();

        return string.IsNullOrWhiteSpace(q)
            ? notes
            : notes.Where(n => n.NameOfNote.Contains(q, StringComparison.OrdinalIgnoreCase)
            || n.BodyOfNote.Contains(q, StringComparison.OrdinalIgnoreCase));
    }
}
