using LaboratoryWork1.Model;

namespace LaboratoryWork1.Services;

public class NotesService
{
    public List<Note> Notes { get; } = new();

    public void Save(Note note)
    {
        var i = Notes.FindIndex(n => n.Id == note.Id);
        if (i >= 0) Notes[i] = note; else Notes.Add(note);
    }

    public IEnumerable<Note> Search(string q) =>
        string.IsNullOrWhiteSpace(q)
            ? Notes.OrderBy(n => n.DateTimeOfNote)
            : Notes.Where(n => n.NameOfNote.Contains(q, StringComparison.OrdinalIgnoreCase)
                            || n.BodyOfNote.Contains(q, StringComparison.OrdinalIgnoreCase))
                   .OrderBy(n => n.DateTimeOfNote);
}
