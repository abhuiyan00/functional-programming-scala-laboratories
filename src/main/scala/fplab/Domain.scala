package fplab

import java.util.Locale

enum Role derives CanEqual:
  case Engineer, Analyst, Manager

final case class ValidationIssue(field: String, message: String) derives CanEqual

final case class TeamMember private (
    name: String,
    email: String,
    role: Role
) derives CanEqual:
  def displayLabel: String = s"$name — $role"

object TeamMember:
  private val EmailPattern = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$".r

  def validate(
      rawName: String,
      rawEmail: String,
      role: Role
  ): Either[Vector[ValidationIssue], TeamMember] =
    val name = rawName.trim
    val email = rawEmail.trim.toLowerCase(Locale.ROOT)

    val nameIssues =
      if name.isEmpty then Vector(ValidationIssue("name", "must not be blank"))
      else
        Vector(
          Option.when(name.length < 2)(
            ValidationIssue("name", "must contain at least two characters")
          ),
          Option.when(!name.forall(isNameCharacter))(
            ValidationIssue("name", "contains unsupported characters")
          )
        ).flatten

    val emailIssues =
      if EmailPattern.matches(email) then Vector.empty
      else Vector(ValidationIssue("email", "must be a valid address"))

    val issues = nameIssues ++ emailIssues
    if issues.isEmpty then Right(TeamMember(name, email, role))
    else Left(issues)

  private def isNameCharacter(character: Char): Boolean =
    character.isLetter || character == ' ' || character == '-' || character == '\''

