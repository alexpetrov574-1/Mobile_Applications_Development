using SQLite;

namespace LaboratoryWork1.Model;

/// <summary>
/// Класс заметки.
/// </summary>
[Table ("Notes")]
public class Note
{
    /// <summary>
    /// Автосвойство, представляющее номер заметки.
    /// </summary>
    [PrimaryKey, AutoIncrement, Column("_id")]
    public int Id { get; set; } = 0;

    /// <summary>
    /// Автосвойство, представляющее имя заметки.
    /// </summary>
    [MaxLength(200)]
    public string NameOfNote { get; set; } = "";

    /// <summary>
    /// Автосвойство, представляющее тело заметки.
    /// </summary>
    public string BodyOfNote { get; set; } = "";

    /// <summary>
    /// Автосвойство, представляющее дату и время заметки, когда назначено.
    /// </summary>
    public DateTime DateTimeOfNote { get; set; } = DateTime.Now;

    /// <summary>
    /// Автосвойство, представляющее дату и время создания заметки.
    /// </summary>
    public DateTime DateTimeOfCreated { get; set; }

    /// <summary>
    /// Автосвойство, представляющее дату и время изменения заметки.
    /// </summary>
    public DateTime DateTimeOfUpdated { get; set; }
}
