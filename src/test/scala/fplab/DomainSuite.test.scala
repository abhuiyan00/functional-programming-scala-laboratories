package fplab

class DomainSuite extends munit.FunSuite:
  test("valid member data is normalized once at the boundary"):
    val result = TeamMember.validate(
      "  Ada Lovelace  ",
      "  ADA@EXAMPLE.COM ",
      Role.Engineer
    )

    result match
      case Right(member) =>
        assertEquals(member.name, "Ada Lovelace")
        assertEquals(member.email, "ada@example.com")
        assertEquals(member.displayLabel, "Ada Lovelace — Engineer")
      case Left(issues) => fail(s"expected valid member, received $issues")

  test("independent validation failures accumulate in deterministic order"):
    assertEquals(
      TeamMember.validate("1", "not-an-address", Role.Analyst),
      Left(
        Vector(
          ValidationIssue("name", "must contain at least two characters"),
          ValidationIssue("name", "contains unsupported characters"),
          ValidationIssue("email", "must be a valid address")
        )
      )
    )

  test("blank names produce one focused name issue"):
    assertEquals(
      TeamMember.validate("   ", "person@example.com", Role.Manager),
      Left(Vector(ValidationIssue("name", "must not be blank")))
    )

