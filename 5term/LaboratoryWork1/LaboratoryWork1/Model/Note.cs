namespace LaboratoryWork1.Model;

/// <summary>
/// Класс заметки.
/// </summary>
public class Note
{
    /// <summary>
    /// Автосвойство, представляющее номер заметки.
    /// </summary>
    public Guid Id { get; set; } = Guid.NewGuid();

    /// <summary>
    /// Автосвойство, представляющее имя заметки.
    /// </summary>
    public string NameOfNote { get; set; } = "";

    /// <summary>
    /// Автосвойство, представляющее тело заметки.
    /// </summary>
    public string BodyOfNote { get; set; } = "";

    /// <summary>
    /// Автосвойство, представляющее дату и время заметки.
    /// </summary>
    public DateTime DateTimeOfNote { get; set; } = DateTime.Now;
}
